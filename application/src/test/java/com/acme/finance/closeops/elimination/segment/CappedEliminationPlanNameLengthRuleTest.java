package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedEliminationPlanNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CappedEliminationPlanNameLengthRule rule = new CappedEliminationPlanNameLengthRule(64);
        CappedEliminationPlan item = CappedEliminationPlans.newCappedEliminationPlan("x", "y");
        item.setName("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
