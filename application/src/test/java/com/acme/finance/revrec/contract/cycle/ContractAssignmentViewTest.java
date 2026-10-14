package com.acme.finance.revrec.contract.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ContractAssignmentViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ContractAssignment item = ContractAssignments.newContractAssignment("code-595", "label-683");
        ContractAssignmentView view = ContractAssignmentViews.toContractAssignmentView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ContractAssignmentViews.toContractAssignmentViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
