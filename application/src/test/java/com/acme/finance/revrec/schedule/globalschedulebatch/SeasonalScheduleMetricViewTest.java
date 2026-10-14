package com.acme.finance.revrec.schedule.globalschedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalScheduleMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalScheduleMetric item = SeasonalScheduleMetrics.newSeasonalScheduleMetric("code-320", "name-633");
        SeasonalScheduleMetricView view = SeasonalScheduleMetricViews.toSeasonalScheduleMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalScheduleMetricViews.toSeasonalScheduleMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
