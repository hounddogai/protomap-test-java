package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationMilestone item = AllocationMilestones.newAllocationMilestone("code-128", "title-758");
        AllocationMilestoneView view = AllocationMilestoneViews.toAllocationMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationMilestoneViews.toAllocationMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
