package com.houarizegai.calculator.theme.properties;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ThemeListTest {

    @Test
    void testGetThemesReturnsUnmodifiableList() {
        Theme light = createTheme("Light");
        ThemeList themeList = new ThemeList();
        themeList.setThemes(List.of(light));

        List<Theme> returnedThemes = themeList.getThemes();
        assertThrows(UnsupportedOperationException.class, returnedThemes::clear);
        assertEquals(1, themeList.getThemes().size());
    }

    @Test
    void testSetThemesCreatesDefensiveCopy() {
        Theme light = createTheme("Light");
        Theme dark = createTheme("Dark");
        List<Theme> sourceList = new ArrayList<>();
        sourceList.add(light);

        ThemeList themeList = new ThemeList();
        themeList.setThemes(sourceList);

        sourceList.add(dark);
        sourceList.clear();

        assertEquals(1, themeList.getThemes().size());
        assertEquals("Light", themeList.getThemes().get(0).getName());
    }

    @Test
    void testSetThemesHandlesNullSafely() {
        ThemeList themeList = new ThemeList();
        themeList.setThemes(null);

        assertTrue(themeList.getThemes().isEmpty());
        assertTrue(themeList.getThemesAsMap().isEmpty());
    }

    @Test
    void testGetThemesAsMapReturnsUnmodifiableMapInInsertionOrder() {
        Theme light = createTheme("Light");
        Theme dark = createTheme("Dark");

        ThemeList themeList = new ThemeList();
        themeList.setThemes(List.of(light, dark));

        Map<String, Theme> themesMap = themeList.getThemesAsMap();
        assertEquals(List.of("Light", "Dark"), new ArrayList<>(themesMap.keySet()));
        assertThrows(UnsupportedOperationException.class, themesMap::clear);
    }

    private Theme createTheme(String name) {
        Theme theme = new Theme();
        theme.setName(name);
        return theme;
    }
}
