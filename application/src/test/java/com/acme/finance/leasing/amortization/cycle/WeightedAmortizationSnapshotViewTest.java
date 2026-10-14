package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedAmortizationSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedAmortizationSnapshot item = WeightedAmortizationSnapshots.newWeightedAmortizationSnapshot("code-88", "name-979");
        WeightedAmortizationSnapshotView view = WeightedAmortizationSnapshotViews.toWeightedAmortizationSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedAmortizationSnapshotViews.toWeightedAmortizationSnapshotViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
