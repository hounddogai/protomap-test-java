package com.acme.finance.fpna.headcountplan.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackHeadcountPlanBudgetDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        FallbackHeadcountPlanBudgetDiscountRangeRule rule = new FallbackHeadcountPlanBudgetDiscountRangeRule(2.4, 4668.6);
        FallbackHeadcountPlanBudget item = FallbackHeadcountPlanBudgets.newFallbackHeadcountPlanBudget("x", "y");
        item.setDiscount(4670.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
