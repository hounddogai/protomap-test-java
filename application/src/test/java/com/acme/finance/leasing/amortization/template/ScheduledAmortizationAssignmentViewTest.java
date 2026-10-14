package com.acme.finance.leasing.amortization.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ScheduledAmortizationAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ScheduledAmortizationAssignment item = ScheduledAmortizationAssignments.newScheduledAmortizationAssignment("code-913", "title-823");
        ScheduledAmortizationAssignmentView view = ScheduledAmortizationAssignmentViews.toScheduledAmortizationAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ScheduledAmortizationAssignmentViews.toScheduledAmortizationAssignmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
