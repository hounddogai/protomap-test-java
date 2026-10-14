package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ConsolidationReviewCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ConsolidationReviewCodeLengthRule rule = new ConsolidationReviewCodeLengthRule(32);
        ConsolidationReview item = ConsolidationReviews.newConsolidationReview("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
