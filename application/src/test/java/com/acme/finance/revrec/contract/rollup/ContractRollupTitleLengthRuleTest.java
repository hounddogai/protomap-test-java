package com.acme.finance.revrec.contract.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ContractRollupTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ContractRollupTitleLengthRule rule = new ContractRollupTitleLengthRule(86400);
        ContractRollup item = ContractRollups.newContractRollup("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
