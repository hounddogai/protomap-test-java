package com.acme.finance.revrec.contract.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractRollupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ContractRollupCodeLengthRule rule = new ContractRollupCodeLengthRule(255);
        ContractRollup item = ContractRollups.newContractRollup("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
