package com.acme.finance.spendctl.policybreach.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PolicyBreachMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PolicyBreachMetric item = PolicyBreachMetrics.newPolicyBreachMetric("code-189", "title-585");
        PolicyBreachMetricView view = PolicyBreachMetricViews.toPolicyBreachMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PolicyBreachMetricViews.toPolicyBreachMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
