package com.acme.finance.closeops.elimination.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationCycleRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        EliminationCycleRequiredExternalRefRule rule = new EliminationCycleRequiredExternalRefRule("elimination cycle needs an entry");
        EliminationCycle item = EliminationCycles.newEliminationCycle("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
