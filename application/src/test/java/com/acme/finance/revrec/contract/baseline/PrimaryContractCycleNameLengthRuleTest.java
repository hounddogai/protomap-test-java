package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryContractCycleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PrimaryContractCycleNameLengthRule rule = new PrimaryContractCycleNameLengthRule(3600);
        PrimaryContractCycle item = PrimaryContractCycles.newPrimaryContractCycle("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
