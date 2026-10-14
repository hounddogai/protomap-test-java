package com.acme.finance.leasing.remeasurement.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedRemeasurementBaselineViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedRemeasurementBaseline item = CappedRemeasurementBaselines.newCappedRemeasurementBaseline("code-694", "name-453");
        CappedRemeasurementBaselineView view = CappedRemeasurementBaselineViews.toCappedRemeasurementBaselineView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedRemeasurementBaselineViews.toCappedRemeasurementBaselineViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
