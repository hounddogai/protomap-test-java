package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationReviewEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        ConsolidationReviewEntityCodeLengthRule rule = new ConsolidationReviewEntityCodeLengthRule(3600);
        ConsolidationReview item = ConsolidationReviews.newConsolidationReview("x", "y");
        item.setEntityCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
