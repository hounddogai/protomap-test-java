package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceReviewRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        StandalonePriceReviewRequiredRegionRule rule = new StandalonePriceReviewRequiredRegionRule("standalone price review needs this field");
        StandalonePriceReview item = StandalonePriceReviews.newStandalonePriceReview("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
