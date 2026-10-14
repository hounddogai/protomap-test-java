package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultReconciliationSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultReconciliationSnapshot item = DefaultReconciliationSnapshots.newDefaultReconciliationSnapshot("code-852", "title-808");
        DefaultReconciliationSnapshotView view = DefaultReconciliationSnapshotViews.toDefaultReconciliationSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultReconciliationSnapshotViews.toDefaultReconciliationSnapshotViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
