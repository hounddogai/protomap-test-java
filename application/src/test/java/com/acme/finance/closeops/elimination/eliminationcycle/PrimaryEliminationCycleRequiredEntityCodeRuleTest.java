package com.acme.finance.closeops.elimination.eliminationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryEliminationCycleRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        PrimaryEliminationCycleRequiredEntityCodeRule rule = new PrimaryEliminationCycleRequiredEntityCodeRule("primary elimination cycle needs a value");
        PrimaryEliminationCycle item = PrimaryEliminationCycles.newPrimaryEliminationCycle("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
