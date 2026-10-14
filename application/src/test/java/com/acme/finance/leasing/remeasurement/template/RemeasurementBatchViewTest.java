package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class RemeasurementBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        RemeasurementBatch item = RemeasurementBatches.newRemeasurementBatch("code-193", "name-244");
        RemeasurementBatchView view = RemeasurementBatchViews.toRemeasurementBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, RemeasurementBatchViews.toRemeasurementBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
