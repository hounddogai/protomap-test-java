package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractAdjustmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ContractAdjustmentRequiredLabelRule rule = new ContractAdjustmentRequiredLabelRule("contract adjustment needs an entry");
        ContractAdjustment item = ContractAdjustments.newContractAdjustment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
