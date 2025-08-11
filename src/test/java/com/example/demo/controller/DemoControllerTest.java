package com.example.demo.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

/**
 * Skeleton template for a controller test using MockMvc.
 *
 * You can use annotations from JUnit 5 such as @ParameterizedTest, @ValueSauce,
 * @CsvSource and @MethodSource for your test data.
 *
 * Example usage of mockMvc for a GET request
 * mockMvc.perform(get("/path-to-your-endpoint").param("your-query-param", param-value))
 *                 .andExpect(status().whateverStatusCodeYouExpect())
 *                 .andExpect(content().string("string-you-expect-in-response")).
 *                 .andExpect(jsonPath("$.jsonField").value("json-value-you-expect"));
 */
@SpringBootTest
@AutoConfigureMockMvc
class DemoControllerTest {
    @Autowired
    private MockMvc mockMvc;

    // add your test cases here

    @ParameterizedTest(name="input={0} -> output{1}")
    @DisplayName("Basic functionality (including special characters)")
    @CsvSource({
            // common words
            "eloquent, loquen",
            "country, ountr",
            "person, erso",
            "xyz, y",
            // exact length 2 -> empty
            "ab, ''",
            // numbers & special characters
            "'123%qwerty+', '23%qwerty'",
            "'!@#$', '@#'",
            "'7*9', '*'",
            "' a ', 'a'"
    })
    void shouldReturnExpectedOutput_forValidInputs(String input,String output) throws Exception {
        mockMvc.perform(get("/remove").param("input",input))
                .andExpect(status().isOk())
                .andExpect(content().string(output));
    }

    @ParameterizedTest(name="invalid input=\"{0}\" should yield 400")
    @DisplayName("Edge cases: length < 2 should return 400 Bad Request")
    @ValueSource(strings = {"", "a"})
    void shouldReturnBadRequest_forInputsShorterThanTwo(String input) throws Exception{
        mockMvc.perform(get("/remove").param("input",input))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("String must have at least 2 characters"));
    }
}
