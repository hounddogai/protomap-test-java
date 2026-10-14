package com.acme.finance.fpna.headcountplan.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackHeadcountPlanSnapshot item = FallbackHeadcountPlanSnapshots.newFallbackHeadcountPlanSnapshot("code-243", "name-88");
        FallbackHeadcountPlanSnapshotView view = FallbackHeadcountPlanSnapshotViews.toFallbackHeadcountPlanSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackHeadcountPlanSnapshotViews.toFallbackHeadcountPlanSnapshotViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
