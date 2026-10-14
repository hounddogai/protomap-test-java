package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalForecastMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalForecastMetric item = SeasonalForecastMetrics.newSeasonalForecastMetric("code-630", "label-801");
        SeasonalForecastMetricView view = SeasonalForecastMetricViews.toSeasonalForecastMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalForecastMetricViews.toSeasonalForecastMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
