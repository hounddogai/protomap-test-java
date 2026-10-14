package com.acme.finance.taxops.taxreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyTaxReturnReviewDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        LegacyTaxReturnReviewDescriptionLengthRule rule = new LegacyTaxReturnReviewDescriptionLengthRule(3600);
        LegacyTaxReturnReview item = LegacyTaxReturnReviews.newLegacyTaxReturnReview("x", "y");
        item.setDescription("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
