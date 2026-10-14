package com.acme.finance.credit.limitbreach.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachSegmentRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        LimitBreachSegmentRequiredReviewerRule rule = new LimitBreachSegmentRequiredReviewerRule("limit breach segment needs an entry");
        LimitBreachSegment item = LimitBreachSegments.newLimitBreachSegment("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
