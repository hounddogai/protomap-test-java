package com.acme.finance.leasing.remeasurement.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedRemeasurementCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedRemeasurementCheckpoint item = CappedRemeasurementCheckpoints.newCappedRemeasurementCheckpoint("code-513", "label-108");
        CappedRemeasurementCheckpointView view = CappedRemeasurementCheckpointViews.toCappedRemeasurementCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedRemeasurementCheckpointViews.toCappedRemeasurementCheckpointViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
