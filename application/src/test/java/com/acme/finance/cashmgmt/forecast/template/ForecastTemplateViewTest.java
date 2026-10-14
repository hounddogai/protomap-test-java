package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ForecastTemplateViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ForecastTemplate item = ForecastTemplates.newForecastTemplate("code-123", "name-477");
        ForecastTemplateView view = ForecastTemplateViews.toForecastTemplateView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ForecastTemplateViews.toForecastTemplateViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
