package com.acme.finance.fpna.driver.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedDriverCycleViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedDriverCycle item = BatchedDriverCycles.newBatchedDriverCycle("code-664", "title-34");
        BatchedDriverCycleView view = BatchedDriverCycleViews.toBatchedDriverCycleView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedDriverCycleViews.toBatchedDriverCycleViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
