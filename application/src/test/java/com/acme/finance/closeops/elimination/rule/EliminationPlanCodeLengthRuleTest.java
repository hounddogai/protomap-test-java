package com.acme.finance.closeops.elimination.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationPlanCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        EliminationPlanCodeLengthRule rule = new EliminationPlanCodeLengthRule(255);
        EliminationPlan item = EliminationPlans.newEliminationPlan("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
