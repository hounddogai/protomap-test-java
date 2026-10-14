package com.acme.finance.fpna.headcountplan.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanBudgetRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        FallbackHeadcountPlanBudgetRequiredTitleRule rule = new FallbackHeadcountPlanBudgetRequiredTitleRule("fallback headcount plan budget needs an entry");
        FallbackHeadcountPlanBudget item = FallbackHeadcountPlanBudgets.newFallbackHeadcountPlanBudget("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
