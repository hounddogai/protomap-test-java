package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackReconciliationDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackReconciliationDraft item = FallbackReconciliationDrafts.newFallbackReconciliationDraft("code-619", "label-441");
        FallbackReconciliationDraftView view = FallbackReconciliationDraftViews.toFallbackReconciliationDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackReconciliationDraftViews.toFallbackReconciliationDraftViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
