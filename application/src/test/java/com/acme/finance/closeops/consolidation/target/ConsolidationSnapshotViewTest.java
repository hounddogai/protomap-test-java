package com.acme.finance.closeops.consolidation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ConsolidationSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ConsolidationSnapshot item = ConsolidationSnapshots.newConsolidationSnapshot("code-854", "label-992");
        ConsolidationSnapshotView view = ConsolidationSnapshotViews.toConsolidationSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ConsolidationSnapshotViews.toConsolidationSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
