package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReconciliationDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReconciliationDraft item = ReconciliationDrafts.newReconciliationDraft("code-201", "label-751");
        ReconciliationDraftView view = ReconciliationDraftViews.toReconciliationDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReconciliationDraftViews.toReconciliationDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
