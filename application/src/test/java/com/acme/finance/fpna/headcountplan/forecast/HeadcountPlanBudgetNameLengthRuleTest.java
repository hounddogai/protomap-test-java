package com.acme.finance.fpna.headcountplan.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanBudgetNameLengthRuleTest {
    @Test
    void flagsALongName() {
        HeadcountPlanBudgetNameLengthRule rule = new HeadcountPlanBudgetNameLengthRule(32);
        HeadcountPlanBudget item = HeadcountPlanBudgets.newHeadcountPlanBudget("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
