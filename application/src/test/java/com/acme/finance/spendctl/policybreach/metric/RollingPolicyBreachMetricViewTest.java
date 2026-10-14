package com.acme.finance.spendctl.policybreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingPolicyBreachMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingPolicyBreachMetric item = RollingPolicyBreachMetrics.newRollingPolicyBreachMetric("code-298", "title-798");
        RollingPolicyBreachMetricView view = RollingPolicyBreachMetricViews.toRollingPolicyBreachMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingPolicyBreachMetricViews.toRollingPolicyBreachMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
