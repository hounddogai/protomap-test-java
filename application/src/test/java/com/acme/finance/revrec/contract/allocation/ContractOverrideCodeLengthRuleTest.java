package com.acme.finance.revrec.contract.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractOverrideCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ContractOverrideCodeLengthRule rule = new ContractOverrideCodeLengthRule(32);
        ContractOverride item = ContractOverrides.newContractOverride("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
