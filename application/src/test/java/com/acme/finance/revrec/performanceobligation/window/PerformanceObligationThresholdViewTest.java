package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PerformanceObligationThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PerformanceObligationThreshold item = PerformanceObligationThresholds.newPerformanceObligationThreshold("code-886", "label-599");
        PerformanceObligationThresholdView view = PerformanceObligationThresholdViews.toPerformanceObligationThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PerformanceObligationThresholdViews.toPerformanceObligationThresholdViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
