package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingPlanRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        RatingPlanRequiredCountryRule rule = new RatingPlanRequiredCountryRule("rating plan needs a value");
        RatingPlan item = RatingPlans.newRatingPlan("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
