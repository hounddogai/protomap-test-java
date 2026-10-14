package com.acme.finance.spendctl.policybreach.breachwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedPolicyBreachAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedPolicyBreachAssignment item = WeightedPolicyBreachAssignments.newWeightedPolicyBreachAssignment("code-910", "label-517");
        WeightedPolicyBreachAssignmentView view = WeightedPolicyBreachAssignmentViews.toWeightedPolicyBreachAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedPolicyBreachAssignmentViews.toWeightedPolicyBreachAssignmentViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
