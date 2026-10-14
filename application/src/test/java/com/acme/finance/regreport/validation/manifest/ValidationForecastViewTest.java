package com.acme.finance.regreport.validation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ValidationForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ValidationForecast item = ValidationForecasts.newValidationForecast("code-201", "name-746");
        ValidationForecastView view = ValidationForecastViews.toValidationForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ValidationForecastViews.toValidationForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
