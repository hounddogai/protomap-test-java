package com.acme.finance.closeops.reconciliation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientReconciliationSummaryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientReconciliationSummary item = LenientReconciliationSummaries.newLenientReconciliationSummary("code-568", "label-654");
        LenientReconciliationSummaryView view = LenientReconciliationSummaryViews.toLenientReconciliationSummaryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientReconciliationSummaryViews.toLenientReconciliationSummaryViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
