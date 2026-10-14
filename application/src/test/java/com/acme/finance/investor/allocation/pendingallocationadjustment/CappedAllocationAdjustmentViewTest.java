package com.acme.finance.investor.allocation.pendingallocationadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CappedAllocationAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CappedAllocationAdjustment item = CappedAllocationAdjustments.newCappedAllocationAdjustment("code-733", "label-322");
        CappedAllocationAdjustmentView view = CappedAllocationAdjustmentViews.toCappedAllocationAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CappedAllocationAdjustmentViews.toCappedAllocationAdjustmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
