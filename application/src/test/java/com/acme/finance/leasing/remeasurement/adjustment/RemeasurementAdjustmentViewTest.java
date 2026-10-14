package com.acme.finance.leasing.remeasurement.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RemeasurementAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RemeasurementAdjustment item = RemeasurementAdjustments.newRemeasurementAdjustment("code-706", "label-888");
        RemeasurementAdjustmentView view = RemeasurementAdjustmentViews.toRemeasurementAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RemeasurementAdjustmentViews.toRemeasurementAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
