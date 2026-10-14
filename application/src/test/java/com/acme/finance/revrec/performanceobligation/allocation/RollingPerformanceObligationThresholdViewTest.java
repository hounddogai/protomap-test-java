package com.acme.finance.revrec.performanceobligation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RollingPerformanceObligationThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RollingPerformanceObligationThreshold item = RollingPerformanceObligationThresholds.newRollingPerformanceObligationThreshold("code-721", "label-15");
        RollingPerformanceObligationThresholdView view = RollingPerformanceObligationThresholdViews.toRollingPerformanceObligationThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RollingPerformanceObligationThresholdViews.toRollingPerformanceObligationThresholdViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
