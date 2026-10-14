package com.acme.finance.closeops.reconciliation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedReconciliationSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedReconciliationSnapshot item = BatchedReconciliationSnapshots.newBatchedReconciliationSnapshot("code-809", "name-387");
        BatchedReconciliationSnapshotView view = BatchedReconciliationSnapshotViews.toBatchedReconciliationSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedReconciliationSnapshotViews.toBatchedReconciliationSnapshotViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
