package com.acme.finance.credit.rating.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingEntryTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RatingEntryTitleLengthRule rule = new RatingEntryTitleLengthRule(120);
        RatingEntry item = RatingEntries.newRatingEntry("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
