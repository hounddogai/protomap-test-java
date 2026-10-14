package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedPerformanceObligationTierViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedPerformanceObligationTier item = CappedPerformanceObligationTiers.newCappedPerformanceObligationTier("code-435", "label-128");
        CappedPerformanceObligationTierView view = CappedPerformanceObligationTierViews.toCappedPerformanceObligationTierView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedPerformanceObligationTierViews.toCappedPerformanceObligationTierViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
