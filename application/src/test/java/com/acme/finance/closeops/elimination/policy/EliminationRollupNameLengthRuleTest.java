package com.acme.finance.closeops.elimination.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationRollupNameLengthRuleTest {
    @Test
    void flagsALongName() {
        EliminationRollupNameLengthRule rule = new EliminationRollupNameLengthRule(120);
        EliminationRollup item = EliminationRollups.newEliminationRollup("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
