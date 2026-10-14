package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractAdjustmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ContractAdjustmentLabelLengthRule rule = new ContractAdjustmentLabelLengthRule(16);
        ContractAdjustment item = ContractAdjustments.newContractAdjustment("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
