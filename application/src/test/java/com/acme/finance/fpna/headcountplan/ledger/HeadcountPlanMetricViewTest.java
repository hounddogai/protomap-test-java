package com.acme.finance.fpna.headcountplan.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class HeadcountPlanMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        HeadcountPlanMetric item = HeadcountPlanMetrics.newHeadcountPlanMetric("code-600", "title-76");
        HeadcountPlanMetricView view = HeadcountPlanMetricViews.toHeadcountPlanMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, HeadcountPlanMetricViews.toHeadcountPlanMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
