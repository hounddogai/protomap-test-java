package com.acme.finance.credit.exposure.exposuresnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RegionalExposureSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RegionalExposureSnapshot item = RegionalExposureSnapshots.newRegionalExposureSnapshot("code-710", "label-65");
        RegionalExposureSnapshotView view = RegionalExposureSnapshotViews.toRegionalExposureSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RegionalExposureSnapshotViews.toRegionalExposureSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
