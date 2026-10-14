package com.acme.finance.revrec.performanceobligation.obligationentry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackPerformanceObligationEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackPerformanceObligationEntry item = FallbackPerformanceObligationEntries.newFallbackPerformanceObligationEntry("code-545", "label-526");
        FallbackPerformanceObligationEntryView view = FallbackPerformanceObligationEntryViews.toFallbackPerformanceObligationEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackPerformanceObligationEntryViews.toFallbackPerformanceObligationEntryViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
