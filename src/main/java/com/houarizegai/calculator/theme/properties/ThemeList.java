package com.houarizegai.calculator.theme.properties;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

public class ThemeList {
    private List<Theme> themes = Collections.emptyList();

    public List<Theme> getThemes() {
        return Collections.unmodifiableList(themes);
    }

    public void setThemes(List<Theme> themes) {
        this.themes = (themes == null)
                ? Collections.emptyList()
                : Collections.unmodifiableList(new ArrayList<>(themes));
    }

    public Map<String, Theme> getThemesAsMap() {
        return Collections.unmodifiableMap(
                themes.stream()
                        .filter(Objects::nonNull)
                        .collect(Collectors.toMap(
                                Theme::getName,
                                Function.identity(),
                                (existing, replacement) -> replacement,
                                LinkedHashMap::new
                        ))
        );
    }
}
