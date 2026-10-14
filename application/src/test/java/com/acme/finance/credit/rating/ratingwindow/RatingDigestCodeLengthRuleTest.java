package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingDigestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RatingDigestCodeLengthRule rule = new RatingDigestCodeLengthRule(86400);
        RatingDigest item = RatingDigests.newRatingDigest("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
