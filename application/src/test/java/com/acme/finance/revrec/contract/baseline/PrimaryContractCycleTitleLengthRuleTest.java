package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryContractCycleTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PrimaryContractCycleTitleLengthRule rule = new PrimaryContractCycleTitleLengthRule(80);
        PrimaryContractCycle item = PrimaryContractCycles.newPrimaryContractCycle("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
