package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveRatingRecordNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AdaptiveRatingRecordNameLengthRule rule = new AdaptiveRatingRecordNameLengthRule(80);
        AdaptiveRatingRecord item = AdaptiveRatingRecords.newAdaptiveRatingRecord("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
