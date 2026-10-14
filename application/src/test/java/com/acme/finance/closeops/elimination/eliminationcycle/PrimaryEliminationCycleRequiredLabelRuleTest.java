package com.acme.finance.closeops.elimination.eliminationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryEliminationCycleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PrimaryEliminationCycleRequiredLabelRule rule = new PrimaryEliminationCycleRequiredLabelRule("primary elimination cycle needs an entry");
        PrimaryEliminationCycle item = PrimaryEliminationCycles.newPrimaryEliminationCycle("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
