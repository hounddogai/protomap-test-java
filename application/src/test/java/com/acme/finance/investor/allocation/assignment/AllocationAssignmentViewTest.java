package com.acme.finance.investor.allocation.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AllocationAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AllocationAssignment item = AllocationAssignments.newAllocationAssignment("code-990", "title-864");
        AllocationAssignmentView view = AllocationAssignmentViews.toAllocationAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AllocationAssignmentViews.toAllocationAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
