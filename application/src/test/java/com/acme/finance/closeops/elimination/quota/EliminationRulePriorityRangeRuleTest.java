package com.acme.finance.closeops.elimination.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationRulePriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        EliminationRulePriorityRangeRule rule = new EliminationRulePriorityRangeRule(16, 86400);
        EliminationRule item = EliminationRules.newEliminationRule("x", "y");
        item.setPriority(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
