package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PerformanceObligationSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PerformanceObligationSnapshot item = PerformanceObligationSnapshots.newPerformanceObligationSnapshot("code-236", "title-495");
        PerformanceObligationSnapshotView view = PerformanceObligationSnapshotViews.toPerformanceObligationSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PerformanceObligationSnapshotViews.toPerformanceObligationSnapshotViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
