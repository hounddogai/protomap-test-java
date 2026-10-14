package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackPerformanceObligationCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackPerformanceObligationCycle item = FallbackPerformanceObligationCycles.newFallbackPerformanceObligationCycle("code-399", "title-762");
        FallbackPerformanceObligationCycleView view = FallbackPerformanceObligationCycleViews.toFallbackPerformanceObligationCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackPerformanceObligationCycleViews.toFallbackPerformanceObligationCycleViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
