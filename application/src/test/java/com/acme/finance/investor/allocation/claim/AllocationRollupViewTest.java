package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationRollupViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationRollup item = AllocationRollups.newAllocationRollup("code-975", "name-92");
        AllocationRollupView view = AllocationRollupViews.toAllocationRollupView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationRollupViews.toAllocationRollupViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
