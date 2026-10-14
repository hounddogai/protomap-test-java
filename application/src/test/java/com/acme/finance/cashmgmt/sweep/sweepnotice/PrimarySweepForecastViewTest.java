package com.acme.finance.cashmgmt.sweep.sweepnotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimarySweepForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimarySweepForecast item = PrimarySweepForecasts.newPrimarySweepForecast("code-92", "name-17");
        PrimarySweepForecastView view = PrimarySweepForecastViews.toPrimarySweepForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimarySweepForecastViews.toPrimarySweepForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
