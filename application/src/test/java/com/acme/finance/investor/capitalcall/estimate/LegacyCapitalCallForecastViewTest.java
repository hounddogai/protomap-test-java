package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyCapitalCallForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyCapitalCallForecast item = LegacyCapitalCallForecasts.newLegacyCapitalCallForecast("code-51", "title-34");
        LegacyCapitalCallForecastView view = LegacyCapitalCallForecastViews.toLegacyCapitalCallForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyCapitalCallForecastViews.toLegacyCapitalCallForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
