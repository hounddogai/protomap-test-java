package com.acme.finance.fpna.headcountplan.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingHeadcountPlanMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingHeadcountPlanMetric item = PendingHeadcountPlanMetrics.newPendingHeadcountPlanMetric("code-280", "name-986");
        PendingHeadcountPlanMetricView view = PendingHeadcountPlanMetricViews.toPendingHeadcountPlanMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingHeadcountPlanMetricViews.toPendingHeadcountPlanMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
