package com.acme.finance.leasing.remeasurement.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedRemeasurementBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedRemeasurementBatch item = WeightedRemeasurementBatches.newWeightedRemeasurementBatch("code-235", "title-989");
        WeightedRemeasurementBatchView view = WeightedRemeasurementBatchViews.toWeightedRemeasurementBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedRemeasurementBatchViews.toWeightedRemeasurementBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
