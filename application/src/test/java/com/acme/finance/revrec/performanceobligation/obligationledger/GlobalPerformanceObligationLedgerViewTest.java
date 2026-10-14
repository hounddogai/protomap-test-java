package com.acme.finance.revrec.performanceobligation.obligationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalPerformanceObligationLedger item = GlobalPerformanceObligationLedgers.newGlobalPerformanceObligationLedger("code-684", "title-121");
        GlobalPerformanceObligationLedgerView view = GlobalPerformanceObligationLedgerViews.toGlobalPerformanceObligationLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalPerformanceObligationLedgerViews.toGlobalPerformanceObligationLedgerViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
