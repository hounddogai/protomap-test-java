package com.acme.finance.closeops.elimination.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationPlanRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        EliminationPlanRequiredCodeRule rule = new EliminationPlanRequiredCodeRule("elimination plan needs this field");
        EliminationPlan item = EliminationPlans.newEliminationPlan("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
