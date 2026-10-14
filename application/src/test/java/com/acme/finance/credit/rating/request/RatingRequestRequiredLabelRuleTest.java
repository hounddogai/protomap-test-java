package com.acme.finance.credit.rating.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingRequestRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        RatingRequestRequiredLabelRule rule = new RatingRequestRequiredLabelRule("rating request needs a value");
        RatingRequest item = RatingRequests.newRatingRequest("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
