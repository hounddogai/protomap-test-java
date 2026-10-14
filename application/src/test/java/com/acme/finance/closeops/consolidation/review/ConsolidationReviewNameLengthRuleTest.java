package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationReviewNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ConsolidationReviewNameLengthRule rule = new ConsolidationReviewNameLengthRule(86400);
        ConsolidationReview item = ConsolidationReviews.newConsolidationReview("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
