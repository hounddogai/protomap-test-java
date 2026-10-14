package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientPerformanceObligationLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientPerformanceObligationLedger item = LenientPerformanceObligationLedgers.newLenientPerformanceObligationLedger("code-524", "label-806");
        LenientPerformanceObligationLedgerView view = LenientPerformanceObligationLedgerViews.toLenientPerformanceObligationLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientPerformanceObligationLedgerViews.toLenientPerformanceObligationLedgerViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
