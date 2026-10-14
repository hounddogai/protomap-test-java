package com.acme.finance.closeops.periodclose.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PeriodCloseForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PeriodCloseForecast item = PeriodCloseForecasts.newPeriodCloseForecast("code-700", "name-560");
        PeriodCloseForecastView view = PeriodCloseForecastViews.toPeriodCloseForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PeriodCloseForecastViews.toPeriodCloseForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
