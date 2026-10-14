package com.acme.finance.revrec.contract.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ContractMilestoneViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ContractMilestone item = ContractMilestones.newContractMilestone("code-233", "name-933");
        ContractMilestoneView view = ContractMilestoneViews.toContractMilestoneView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ContractMilestoneViews.toContractMilestoneViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
