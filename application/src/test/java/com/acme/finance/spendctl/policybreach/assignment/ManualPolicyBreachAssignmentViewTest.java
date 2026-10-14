package com.acme.finance.spendctl.policybreach.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualPolicyBreachAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualPolicyBreachAssignment item = ManualPolicyBreachAssignments.newManualPolicyBreachAssignment("code-575", "name-422");
        ManualPolicyBreachAssignmentView view = ManualPolicyBreachAssignmentViews.toManualPolicyBreachAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualPolicyBreachAssignmentViews.toManualPolicyBreachAssignmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
