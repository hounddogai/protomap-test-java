package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientBillingMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientBillingMetric item = LenientBillingMetrics.newLenientBillingMetric("code-977", "label-233");
        LenientBillingMetricView view = LenientBillingMetricViews.toLenientBillingMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientBillingMetricViews.toLenientBillingMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
