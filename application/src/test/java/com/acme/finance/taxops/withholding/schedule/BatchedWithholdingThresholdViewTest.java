package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedWithholdingThresholdViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedWithholdingThreshold item = BatchedWithholdingThresholds.newBatchedWithholdingThreshold("code-907", "title-825");
        BatchedWithholdingThresholdView view = BatchedWithholdingThresholdViews.toBatchedWithholdingThresholdView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedWithholdingThresholdViews.toBatchedWithholdingThresholdViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
