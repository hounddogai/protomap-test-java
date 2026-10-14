package com.acme.finance.closeops.accrual.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedAccrualSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedAccrualSnapshot item = WeightedAccrualSnapshots.newWeightedAccrualSnapshot("code-529", "label-470");
        WeightedAccrualSnapshotView view = WeightedAccrualSnapshotViews.toWeightedAccrualSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedAccrualSnapshotViews.toWeightedAccrualSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
