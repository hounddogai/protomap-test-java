package com.acme.finance.investor.allocation.allocationadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimaryAllocationAdjustmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimaryAllocationAdjustment item = PrimaryAllocationAdjustments.newPrimaryAllocationAdjustment("code-231", "name-310");
        PrimaryAllocationAdjustmentView view = PrimaryAllocationAdjustmentViews.toPrimaryAllocationAdjustmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimaryAllocationAdjustmentViews.toPrimaryAllocationAdjustmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
