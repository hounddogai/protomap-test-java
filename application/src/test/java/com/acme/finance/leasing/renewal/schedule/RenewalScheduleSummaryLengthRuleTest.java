package com.acme.finance.leasing.renewal.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalScheduleSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        RenewalScheduleSummaryLengthRule rule = new RenewalScheduleSummaryLengthRule(86400);
        RenewalSchedule item = RenewalSchedules.newRenewalSchedule("x", "y");
        item.setSummary("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
