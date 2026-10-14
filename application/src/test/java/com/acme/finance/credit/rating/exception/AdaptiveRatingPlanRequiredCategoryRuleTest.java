package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveRatingPlanRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        AdaptiveRatingPlanRequiredCategoryRule rule = new AdaptiveRatingPlanRequiredCategoryRule("adaptive rating plan needs an entry");
        AdaptiveRatingPlan item = AdaptiveRatingPlans.newAdaptiveRatingPlan("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
