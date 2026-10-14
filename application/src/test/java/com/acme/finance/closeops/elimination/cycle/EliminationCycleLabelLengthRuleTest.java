package com.acme.finance.closeops.elimination.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationCycleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        EliminationCycleLabelLengthRule rule = new EliminationCycleLabelLengthRule(80);
        EliminationCycle item = EliminationCycles.newEliminationCycle("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
