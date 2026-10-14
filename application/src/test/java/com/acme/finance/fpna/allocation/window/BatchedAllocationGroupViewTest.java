package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedAllocationGroupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedAllocationGroup item = BatchedAllocationGroups.newBatchedAllocationGroup("code-900", "label-492");
        BatchedAllocationGroupView view = BatchedAllocationGroupViews.toBatchedAllocationGroupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedAllocationGroupViews.toBatchedAllocationGroupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
