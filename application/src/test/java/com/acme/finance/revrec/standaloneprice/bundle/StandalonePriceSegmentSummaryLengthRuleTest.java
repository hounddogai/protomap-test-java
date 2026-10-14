package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceSegmentSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        StandalonePriceSegmentSummaryLengthRule rule = new StandalonePriceSegmentSummaryLengthRule(1000);
        StandalonePriceSegment item = StandalonePriceSegments.newStandalonePriceSegment("x", "y");
        item.setSummary("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
