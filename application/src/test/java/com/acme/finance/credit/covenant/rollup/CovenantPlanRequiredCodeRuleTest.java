package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantPlanRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CovenantPlanRequiredCodeRule rule = new CovenantPlanRequiredCodeRule("covenant plan needs an entry");
        CovenantPlan item = CovenantPlans.newCovenantPlan("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
