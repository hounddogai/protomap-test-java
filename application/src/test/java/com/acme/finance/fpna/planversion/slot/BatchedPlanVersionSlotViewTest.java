package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedPlanVersionSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedPlanVersionSlot item = BatchedPlanVersionSlots.newBatchedPlanVersionSlot("code-899", "name-172");
        BatchedPlanVersionSlotView view = BatchedPlanVersionSlotViews.toBatchedPlanVersionSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedPlanVersionSlotViews.toBatchedPlanVersionSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
