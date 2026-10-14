package com.acme.finance.closeops.reconciliation.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ReconciliationSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ReconciliationSnapshot item = ReconciliationSnapshots.newReconciliationSnapshot("code-303", "name-350");
        ReconciliationSnapshotView view = ReconciliationSnapshotViews.toReconciliationSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ReconciliationSnapshotViews.toReconciliationSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
