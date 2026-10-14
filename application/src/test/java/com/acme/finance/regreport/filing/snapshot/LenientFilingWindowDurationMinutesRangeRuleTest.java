package com.acme.finance.regreport.filing.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientFilingWindowDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        LenientFilingWindowDurationMinutesRangeRule rule = new LenientFilingWindowDurationMinutesRangeRule(16, 255);
        LenientFilingWindow item = LenientFilingWindows.newLenientFilingWindow("x", "y");
        item.setDurationMinutes(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
