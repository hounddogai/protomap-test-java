package com.acme.finance.investor.distribution.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class SeasonalDistributionSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        SeasonalDistributionSnapshot item = SeasonalDistributionSnapshots.newSeasonalDistributionSnapshot("code-549", "label-571");
        SeasonalDistributionSnapshotView view = SeasonalDistributionSnapshotViews.toSeasonalDistributionSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, SeasonalDistributionSnapshotViews.toSeasonalDistributionSnapshotViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
