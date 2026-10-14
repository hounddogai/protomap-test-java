package com.acme.finance.revrec.standaloneprice.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePricePreferenceSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        StandalonePricePreferenceSegmentLengthRule rule = new StandalonePricePreferenceSegmentLengthRule(255);
        StandalonePricePreference item = StandalonePricePreferences.newStandalonePricePreference("x", "y");
        item.setSegment("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
