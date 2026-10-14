package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationBatchViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationBatch item = AllocationBatches.newAllocationBatch("code-257", "name-824");
        AllocationBatchView view = AllocationBatchViews.toAllocationBatchView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationBatchViews.toAllocationBatchViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
