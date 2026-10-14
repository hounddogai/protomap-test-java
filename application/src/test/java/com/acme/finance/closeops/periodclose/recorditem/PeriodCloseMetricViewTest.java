package com.acme.finance.closeops.periodclose.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PeriodCloseMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PeriodCloseMetric item = PeriodCloseMetrics.newPeriodCloseMetric("code-541", "name-194");
        PeriodCloseMetricView view = PeriodCloseMetricViews.toPeriodCloseMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PeriodCloseMetricViews.toPeriodCloseMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
