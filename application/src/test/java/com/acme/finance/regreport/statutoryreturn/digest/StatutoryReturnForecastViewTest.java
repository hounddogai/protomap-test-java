package com.acme.finance.regreport.statutoryreturn.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StatutoryReturnForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StatutoryReturnForecast item = StatutoryReturnForecasts.newStatutoryReturnForecast("code-509", "title-911");
        StatutoryReturnForecastView view = StatutoryReturnForecastViews.toStatutoryReturnForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StatutoryReturnForecastViews.toStatutoryReturnForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
