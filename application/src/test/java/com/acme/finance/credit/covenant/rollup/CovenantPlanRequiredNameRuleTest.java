package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantPlanRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CovenantPlanRequiredNameRule rule = new CovenantPlanRequiredNameRule("covenant plan needs this field");
        CovenantPlan item = CovenantPlans.newCovenantPlan("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
