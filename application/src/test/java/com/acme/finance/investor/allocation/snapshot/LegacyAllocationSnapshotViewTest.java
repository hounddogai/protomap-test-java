package com.acme.finance.investor.allocation.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LegacyAllocationSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LegacyAllocationSnapshot item = LegacyAllocationSnapshots.newLegacyAllocationSnapshot("code-55", "title-438");
        LegacyAllocationSnapshotView view = LegacyAllocationSnapshotViews.toLegacyAllocationSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LegacyAllocationSnapshotViews.toLegacyAllocationSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
