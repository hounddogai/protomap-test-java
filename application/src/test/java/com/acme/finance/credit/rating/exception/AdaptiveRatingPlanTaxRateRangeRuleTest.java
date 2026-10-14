package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveRatingPlanTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        AdaptiveRatingPlanTaxRateRangeRule rule = new AdaptiveRatingPlanTaxRateRangeRule(6.7, 562.9);
        AdaptiveRatingPlan item = AdaptiveRatingPlans.newAdaptiveRatingPlan("x", "y");
        item.setTaxRate(564.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
