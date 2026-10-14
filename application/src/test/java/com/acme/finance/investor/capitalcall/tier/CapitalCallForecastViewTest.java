package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CapitalCallForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CapitalCallForecast item = CapitalCallForecasts.newCapitalCallForecast("code-705", "label-381");
        CapitalCallForecastView view = CapitalCallForecastViews.toCapitalCallForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CapitalCallForecastViews.toCapitalCallForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
