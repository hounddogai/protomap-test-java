package com.acme.finance.closeops.elimination.eliminationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryEliminationCycleRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        PrimaryEliminationCycleRequiredDescriptionRule rule = new PrimaryEliminationCycleRequiredDescriptionRule("primary elimination cycle needs an entry");
        PrimaryEliminationCycle item = PrimaryEliminationCycles.newPrimaryEliminationCycle("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
