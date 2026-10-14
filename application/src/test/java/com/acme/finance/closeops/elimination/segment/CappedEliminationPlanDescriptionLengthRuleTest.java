package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedEliminationPlanDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        CappedEliminationPlanDescriptionLengthRule rule = new CappedEliminationPlanDescriptionLengthRule(32);
        CappedEliminationPlan item = CappedEliminationPlans.newCappedEliminationPlan("x", "y");
        item.setDescription("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
