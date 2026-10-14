package com.acme.finance.revrec.contract.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class WeightedContractAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        WeightedContractAssignment item = WeightedContractAssignments.newWeightedContractAssignment("code-773", "label-878");
        WeightedContractAssignmentView view = WeightedContractAssignmentViews.toWeightedContractAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, WeightedContractAssignmentViews.toWeightedContractAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
