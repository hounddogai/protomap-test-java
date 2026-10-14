package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedPoolThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedPoolThreshold item = BatchedPoolThresholds.newBatchedPoolThreshold("code-360", "name-950");
        BatchedPoolThresholdView view = BatchedPoolThresholdViews.toBatchedPoolThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedPoolThresholdViews.toBatchedPoolThresholdViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
