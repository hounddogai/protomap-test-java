package com.acme.finance.fpna.headcountplan.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanBudgetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        FallbackHeadcountPlanBudgetRequiredCodeRule rule = new FallbackHeadcountPlanBudgetRequiredCodeRule("fallback headcount plan budget needs this field");
        FallbackHeadcountPlanBudget item = FallbackHeadcountPlanBudgets.newFallbackHeadcountPlanBudget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
