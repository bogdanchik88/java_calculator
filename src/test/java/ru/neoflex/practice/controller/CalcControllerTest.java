package ru.neoflex.practice.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.hamcrest.Matchers.*;

@WebMvcTest(CalcController.class)
public class CalcControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void testPlus() throws Exception {
        mockMvc.perform(get("/plus/6/6"))
                .andExpect(status().isOk())
                .andExpect(content().string("12"));
    }

    @Test
    public void testMinus() throws Exception {
        mockMvc.perform(get("/minus/30/11"))
                .andExpect(status().isOk())
                .andExpect(content().string("19"));
    }

    @Test
    public void testPlusWithNegativeNumbers() throws Exception {
        mockMvc.perform(get("/plus/-7/-1"))
                .andExpect(status().isOk())
                .andExpect(content().string("-8"));
    }

    @Test
    public void testMinusWithNegativeNumbers() throws Exception {
        mockMvc.perform(get("/minus/5/-9"))
                .andExpect(status().isOk())
                .andExpect(content().string("14"));
    }

    @Test
    public void testPlusWithZero() throws Exception {
        mockMvc.perform(get("/plus/0/12"))
                .andExpect(status().isOk())
                .andExpect(content().string("12"));
    }

    @Test
    public void testMinusWithZero() throws Exception {
        mockMvc.perform(get("/minus/10/0"))
                .andExpect(status().isOk())
                .andExpect(content().string("10"));
    }
}