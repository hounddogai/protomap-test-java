package com.acme.finance.fpna.headcountplan.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryHeadcountPlanBudgetMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        PrimaryHeadcountPlanBudgetMinimumRangeRule rule = new PrimaryHeadcountPlanBudgetMinimumRangeRule(5.6, 4658.0);
        PrimaryHeadcountPlanBudget item = PrimaryHeadcountPlanBudgets.newPrimaryHeadcountPlanBudget("x", "y");
        item.setMinimum(4659.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
