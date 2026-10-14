package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryContractCycleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PrimaryContractCycleRequiredNameRule rule = new PrimaryContractCycleRequiredNameRule("primary contract cycle needs an entry");
        PrimaryContractCycle item = PrimaryContractCycles.newPrimaryContractCycle("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
