package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PerformanceObligationAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PerformanceObligationAssignment item = PerformanceObligationAssignments.newPerformanceObligationAssignment("code-270", "name-773");
        PerformanceObligationAssignmentView view = PerformanceObligationAssignmentViews.toPerformanceObligationAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PerformanceObligationAssignmentViews.toPerformanceObligationAssignmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
