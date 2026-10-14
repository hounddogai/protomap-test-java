package com.acme.finance.taxops.withholding.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalWithholdingSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalWithholdingSnapshot item = SeasonalWithholdingSnapshots.newSeasonalWithholdingSnapshot("code-254", "title-9");
        SeasonalWithholdingSnapshotView view = SeasonalWithholdingSnapshotViews.toSeasonalWithholdingSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalWithholdingSnapshotViews.toSeasonalWithholdingSnapshotViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
