package com.acme.finance.revrec.schedule.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduleMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduleMetric item = ScheduleMetrics.newScheduleMetric("code-250", "title-994");
        ScheduleMetricView view = ScheduleMetricViews.toScheduleMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduleMetricViews.toScheduleMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
