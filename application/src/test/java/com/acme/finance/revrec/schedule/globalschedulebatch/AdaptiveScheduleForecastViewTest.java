package com.acme.finance.revrec.schedule.globalschedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AdaptiveScheduleForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AdaptiveScheduleForecast item = AdaptiveScheduleForecasts.newAdaptiveScheduleForecast("code-744", "name-210");
        AdaptiveScheduleForecastView view = AdaptiveScheduleForecastViews.toAdaptiveScheduleForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AdaptiveScheduleForecastViews.toAdaptiveScheduleForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
