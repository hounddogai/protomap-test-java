package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceReviewRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        StandalonePriceReviewRequiredLabelRule rule = new StandalonePriceReviewRequiredLabelRule("standalone price review needs this field");
        StandalonePriceReview item = StandalonePriceReviews.newStandalonePriceReview("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
