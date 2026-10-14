package com.acme.finance.fpna.allocation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationPlanViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationPlan item = AllocationPlans.newAllocationPlan("code-43", "label-58");
        AllocationPlanView view = AllocationPlanViews.toAllocationPlanView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationPlanViews.toAllocationPlanViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
