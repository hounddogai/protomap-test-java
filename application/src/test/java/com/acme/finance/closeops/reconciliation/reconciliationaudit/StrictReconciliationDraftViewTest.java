package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class StrictReconciliationDraftViewTest {
    @Test
    void showsTheStatusInCapitals() {
        StrictReconciliationDraft item = StrictReconciliationDrafts.newStrictReconciliationDraft("code-391", "title-144");
        StrictReconciliationDraftView view = StrictReconciliationDraftViews.toStrictReconciliationDraftView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, StrictReconciliationDraftViews.toStrictReconciliationDraftViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
