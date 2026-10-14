package com.acme.finance.closeops.elimination.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationRollupRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        EliminationRollupRequiredSourceRule rule = new EliminationRollupRequiredSourceRule("elimination rollup needs this field");
        EliminationRollup item = EliminationRollups.newEliminationRollup("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
