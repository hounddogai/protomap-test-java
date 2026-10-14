package com.acme.finance.cashmgmt.pool.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedPoolSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedPoolSlot item = BatchedPoolSlots.newBatchedPoolSlot("code-605", "label-86");
        BatchedPoolSlotView view = BatchedPoolSlotViews.toBatchedPoolSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedPoolSlotViews.toBatchedPoolSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
