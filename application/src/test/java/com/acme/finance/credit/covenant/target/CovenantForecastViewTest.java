package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CovenantForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CovenantForecast item = CovenantForecasts.newCovenantForecast("code-432", "title-710");
        CovenantForecastView view = CovenantForecastViews.toCovenantForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CovenantForecastViews.toCovenantForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
