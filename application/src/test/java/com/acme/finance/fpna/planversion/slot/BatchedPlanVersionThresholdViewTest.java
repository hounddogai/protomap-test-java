package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedPlanVersionThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedPlanVersionThreshold item = BatchedPlanVersionThresholds.newBatchedPlanVersionThreshold("code-92", "label-555");
        BatchedPlanVersionThresholdView view = BatchedPlanVersionThresholdViews.toBatchedPlanVersionThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedPlanVersionThresholdViews.toBatchedPlanVersionThresholdViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
