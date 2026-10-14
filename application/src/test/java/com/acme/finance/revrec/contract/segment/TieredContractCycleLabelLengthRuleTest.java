package com.acme.finance.revrec.contract.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredContractCycleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        TieredContractCycleLabelLengthRule rule = new TieredContractCycleLabelLengthRule(80);
        TieredContractCycle item = TieredContractCycles.newTieredContractCycle("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
