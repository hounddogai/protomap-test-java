package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyCovenantForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyCovenantForecast item = LegacyCovenantForecasts.newLegacyCovenantForecast("code-609", "title-882");
        LegacyCovenantForecastView view = LegacyCovenantForecastViews.toLegacyCovenantForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyCovenantForecastViews.toLegacyCovenantForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
