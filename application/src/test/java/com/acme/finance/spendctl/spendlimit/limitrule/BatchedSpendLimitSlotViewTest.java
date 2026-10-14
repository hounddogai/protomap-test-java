package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedSpendLimitSlotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedSpendLimitSlot item = BatchedSpendLimitSlots.newBatchedSpendLimitSlot("code-508", "name-654");
        BatchedSpendLimitSlotView view = BatchedSpendLimitSlotViews.toBatchedSpendLimitSlotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedSpendLimitSlotViews.toBatchedSpendLimitSlotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
