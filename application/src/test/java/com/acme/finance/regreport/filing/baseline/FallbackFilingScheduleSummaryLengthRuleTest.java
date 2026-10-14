package com.acme.finance.regreport.filing.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackFilingScheduleSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        FallbackFilingScheduleSummaryLengthRule rule = new FallbackFilingScheduleSummaryLengthRule(1000);
        FallbackFilingSchedule item = FallbackFilingSchedules.newFallbackFilingSchedule("x", "y");
        item.setSummary("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
