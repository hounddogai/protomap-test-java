package com.acme.finance.leasing.renewal.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalScheduleRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        RenewalScheduleRequiredSummaryRule rule = new RenewalScheduleRequiredSummaryRule("renewal schedule needs a value");
        RenewalSchedule item = RenewalSchedules.newRenewalSchedule("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
