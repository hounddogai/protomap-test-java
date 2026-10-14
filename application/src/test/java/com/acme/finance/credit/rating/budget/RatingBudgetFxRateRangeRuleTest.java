package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingBudgetFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        RatingBudgetFxRateRangeRule rule = new RatingBudgetFxRateRangeRule(2.0, 2404.1);
        RatingBudget item = RatingBudgets.newRatingBudget("x", "y");
        item.setFxRate(2405.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
