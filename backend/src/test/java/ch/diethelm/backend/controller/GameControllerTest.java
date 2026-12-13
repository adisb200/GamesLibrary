package ch.diethelm.backend.controller;

import ch.diethelm.backend.model.Game;
import ch.diethelm.backend.service.GameService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;
import java.util.NoSuchElementException;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(GameController.class)
class GameControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private GameService gameService;

    @Test
    void getAllGames_zweiSpiele_liefert200UndZweiEintraege() throws Exception {
        Game halo = Game.builder().id(1L).title("Halo").releaseDate(LocalDate.of(2007, 10, 10)).build();
        Game PvZ = Game.builder().id(2L).title("PvZ").releaseDate(LocalDate.of(2020, 9, 17)).build();
        when(gameService.getAllGames()).thenReturn(List.of(halo, PvZ));

        mockMvc.perform(get("/api/games"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].title").value("Halo"));
    }

    @Test
    void searchByTitle_einTreffer_liefert200UndTitel() throws Exception {
        Game halo = Game.builder().id(1L).title("Halo").releaseDate(LocalDate.of(2007, 10, 10)).build();
        when(gameService.searchByTitle("halo")).thenReturn(List.of(halo));

        mockMvc.perform(get("/api/games/search").param("title", "halo"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].title").value("Halo"));
    }

    @Test
    void getGameById_unbekannteId_liefert404MitMessage() throws Exception {
        when(gameService.getGameById(99L)).thenThrow(new NoSuchElementException("Spiel 99 nicht gefunden"));

        mockMvc.perform(get("/api/games/99"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.message").exists());
    }
}