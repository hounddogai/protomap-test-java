package com.acme.finance.investor.distribution.distributionmanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DistributionSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DistributionSnapshot item = DistributionSnapshots.newDistributionSnapshot("code-405", "title-571");
        DistributionSnapshotView view = DistributionSnapshotViews.toDistributionSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DistributionSnapshotViews.toDistributionSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
