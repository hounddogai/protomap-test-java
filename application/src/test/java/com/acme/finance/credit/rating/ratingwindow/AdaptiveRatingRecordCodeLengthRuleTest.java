package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveRatingRecordCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AdaptiveRatingRecordCodeLengthRule rule = new AdaptiveRatingRecordCodeLengthRule(16);
        AdaptiveRatingRecord item = AdaptiveRatingRecords.newAdaptiveRatingRecord("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
