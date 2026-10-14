package com.acme.finance.investor.allocation.allocationassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackAllocationAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackAllocationAssignment item = FallbackAllocationAssignments.newFallbackAllocationAssignment("code-397", "title-317");
        FallbackAllocationAssignmentView view = FallbackAllocationAssignmentViews.toFallbackAllocationAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackAllocationAssignmentViews.toFallbackAllocationAssignmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
