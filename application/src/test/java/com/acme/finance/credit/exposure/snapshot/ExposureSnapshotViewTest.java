package com.acme.finance.credit.exposure.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ExposureSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ExposureSnapshot item = ExposureSnapshots.newExposureSnapshot("code-545", "name-533");
        ExposureSnapshotView view = ExposureSnapshotViews.toExposureSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ExposureSnapshotViews.toExposureSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
