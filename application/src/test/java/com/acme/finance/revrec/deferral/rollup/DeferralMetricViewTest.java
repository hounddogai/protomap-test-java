package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DeferralMetricViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DeferralMetric item = DeferralMetrics.newDeferralMetric("code-506", "title-171");
        DeferralMetricView view = DeferralMetricViews.toDeferralMetricView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DeferralMetricViews.toDeferralMetricViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
