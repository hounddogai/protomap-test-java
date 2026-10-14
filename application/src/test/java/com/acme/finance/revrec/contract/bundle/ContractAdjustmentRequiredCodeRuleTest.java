package com.acme.finance.revrec.contract.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractAdjustmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ContractAdjustmentRequiredCodeRule rule = new ContractAdjustmentRequiredCodeRule("contract adjustment needs a value");
        ContractAdjustment item = ContractAdjustments.newContractAdjustment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
