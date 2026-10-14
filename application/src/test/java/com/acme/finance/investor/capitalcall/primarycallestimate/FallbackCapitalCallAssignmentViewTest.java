package com.acme.finance.investor.capitalcall.primarycallestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class FallbackCapitalCallAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        FallbackCapitalCallAssignment item = FallbackCapitalCallAssignments.newFallbackCapitalCallAssignment("code-632", "title-300");
        FallbackCapitalCallAssignmentView view = FallbackCapitalCallAssignmentViews.toFallbackCapitalCallAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, FallbackCapitalCallAssignmentViews.toFallbackCapitalCallAssignmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
