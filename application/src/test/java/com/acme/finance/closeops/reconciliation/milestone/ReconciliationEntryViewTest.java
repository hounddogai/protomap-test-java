package com.acme.finance.closeops.reconciliation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReconciliationEntryViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReconciliationEntry item = ReconciliationEntries.newReconciliationEntry("code-916", "label-652");
        ReconciliationEntryView view = ReconciliationEntryViews.toReconciliationEntryView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReconciliationEntryViews.toReconciliationEntryViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
