package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AccrualSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AccrualSnapshot item = AccrualSnapshots.newAccrualSnapshot("code-735", "label-96");
        AccrualSnapshotView view = AccrualSnapshotViews.toAccrualSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AccrualSnapshotViews.toAccrualSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
