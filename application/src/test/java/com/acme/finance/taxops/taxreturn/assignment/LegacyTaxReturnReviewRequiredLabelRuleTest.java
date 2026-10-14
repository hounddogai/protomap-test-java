package com.acme.finance.taxops.taxreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyTaxReturnReviewRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LegacyTaxReturnReviewRequiredLabelRule rule = new LegacyTaxReturnReviewRequiredLabelRule("legacy tax return review needs a value");
        LegacyTaxReturnReview item = LegacyTaxReturnReviews.newLegacyTaxReturnReview("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
