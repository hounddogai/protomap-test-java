package com.acme.finance.investor.commitment.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class GlobalCommitmentSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        GlobalCommitmentSnapshot item = GlobalCommitmentSnapshots.newGlobalCommitmentSnapshot("code-868", "label-418");
        GlobalCommitmentSnapshotView view = GlobalCommitmentSnapshotViews.toGlobalCommitmentSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, GlobalCommitmentSnapshotViews.toGlobalCommitmentSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
