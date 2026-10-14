package com.acme.finance.regreport.template.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class TemplateForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        TemplateForecast item = TemplateForecasts.newTemplateForecast("code-995", "name-804");
        TemplateForecastView view = TemplateForecastViews.toTemplateForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, TemplateForecastViews.toTemplateForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
