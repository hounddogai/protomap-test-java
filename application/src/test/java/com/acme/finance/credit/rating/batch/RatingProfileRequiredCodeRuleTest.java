package com.acme.finance.credit.rating.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingProfileRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RatingProfileRequiredCodeRule rule = new RatingProfileRequiredCodeRule("rating profile needs this field");
        RatingProfile item = RatingProfiles.newRatingProfile("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
