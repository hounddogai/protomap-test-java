package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryRatingPlanCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        PrimaryRatingPlanCostRangeRule rule = new PrimaryRatingPlanCostRangeRule(2.1, 4239.2);
        PrimaryRatingPlan item = PrimaryRatingPlans.newPrimaryRatingPlan("x", "y");
        item.setCost(4240.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
