package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AmortizationAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AmortizationAssignment item = AmortizationAssignments.newAmortizationAssignment("code-828", "label-851");
        AmortizationAssignmentView view = AmortizationAssignmentViews.toAmortizationAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AmortizationAssignmentViews.toAmortizationAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
