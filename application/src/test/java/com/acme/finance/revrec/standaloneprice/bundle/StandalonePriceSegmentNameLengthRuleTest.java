package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceSegmentNameLengthRuleTest {
    @Test
    void flagsALongName() {
        StandalonePriceSegmentNameLengthRule rule = new StandalonePriceSegmentNameLengthRule(255);
        StandalonePriceSegment item = StandalonePriceSegments.newStandalonePriceSegment("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
