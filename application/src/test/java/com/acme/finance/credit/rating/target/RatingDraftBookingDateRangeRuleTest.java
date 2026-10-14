package com.acme.finance.credit.rating.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingDraftBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        RatingDraftBookingDateRangeRule rule = new RatingDraftBookingDateRangeRule(255, 1000);
        RatingDraft item = RatingDrafts.newRatingDraft("x", "y");
        item.setBookingDate(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
