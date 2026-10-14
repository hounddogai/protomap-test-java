package com.acme.finance.regreport.filing.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalFilingSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalFilingSnapshot item = RegionalFilingSnapshots.newRegionalFilingSnapshot("code-466", "label-901");
        RegionalFilingSnapshotView view = RegionalFilingSnapshotViews.toRegionalFilingSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalFilingSnapshotViews.toRegionalFilingSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
