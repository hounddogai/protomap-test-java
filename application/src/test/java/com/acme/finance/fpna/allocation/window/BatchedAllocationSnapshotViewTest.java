package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedAllocationSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedAllocationSnapshot item = BatchedAllocationSnapshots.newBatchedAllocationSnapshot("code-126", "title-103");
        BatchedAllocationSnapshotView view = BatchedAllocationSnapshotViews.toBatchedAllocationSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedAllocationSnapshotViews.toBatchedAllocationSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
