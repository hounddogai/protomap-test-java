package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RatingDigestRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        RatingDigestRequiredFiscalPeriodRule rule = new RatingDigestRequiredFiscalPeriodRule("rating digest needs an entry");
        RatingDigest item = RatingDigests.newRatingDigest("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
