package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictForecastMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictForecastMetric item = StrictForecastMetrics.newStrictForecastMetric("code-290", "title-133");
        StrictForecastMetricView view = StrictForecastMetricViews.toStrictForecastMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictForecastMetricViews.toStrictForecastMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
