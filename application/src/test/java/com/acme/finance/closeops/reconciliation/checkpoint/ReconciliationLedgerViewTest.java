package com.acme.finance.closeops.reconciliation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReconciliationLedgerViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReconciliationLedger item = ReconciliationLedgers.newReconciliationLedger("code-157", "name-807");
        ReconciliationLedgerView view = ReconciliationLedgerViews.toReconciliationLedgerView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReconciliationLedgerViews.toReconciliationLedgerViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
