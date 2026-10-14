package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryRatingPlanInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        PrimaryRatingPlanInterestRateRangeRule rule = new PrimaryRatingPlanInterestRateRangeRule(7.9, 531.4);
        PrimaryRatingPlan item = PrimaryRatingPlans.newPrimaryRatingPlan("x", "y");
        item.setInterestRate(532.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
