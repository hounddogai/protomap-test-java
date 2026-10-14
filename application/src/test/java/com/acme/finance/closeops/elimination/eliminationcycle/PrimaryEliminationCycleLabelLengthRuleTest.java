package com.acme.finance.closeops.elimination.eliminationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryEliminationCycleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PrimaryEliminationCycleLabelLengthRule rule = new PrimaryEliminationCycleLabelLengthRule(255);
        PrimaryEliminationCycle item = PrimaryEliminationCycles.newPrimaryEliminationCycle("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
