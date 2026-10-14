package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PerformanceObligationRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PerformanceObligationRollup item = PerformanceObligationRollups.newPerformanceObligationRollup("code-529", "title-427");
        PerformanceObligationRollupView view = PerformanceObligationRollupViews.toPerformanceObligationRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PerformanceObligationRollupViews.toPerformanceObligationRollupViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
