package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryContractCycleRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        PrimaryContractCycleRequiredTitleRule rule = new PrimaryContractCycleRequiredTitleRule("primary contract cycle needs this field");
        PrimaryContractCycle item = PrimaryContractCycles.newPrimaryContractCycle("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
