package com.acme.finance.revrec.performanceobligation.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PerformanceObligationAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PerformanceObligationAdjustment item = PerformanceObligationAdjustments.newPerformanceObligationAdjustment("code-957", "label-629");
        PerformanceObligationAdjustmentView view = PerformanceObligationAdjustmentViews.toPerformanceObligationAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PerformanceObligationAdjustmentViews.toPerformanceObligationAdjustmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
