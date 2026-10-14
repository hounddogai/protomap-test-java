package com.acme.finance.leasing.renewal.renewalschedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualRenewalScheduleLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        ManualRenewalScheduleLocaleLengthRule rule = new ManualRenewalScheduleLocaleLengthRule(3600);
        ManualRenewalSchedule item = ManualRenewalSchedules.newManualRenewalSchedule("x", "y");
        item.setLocale("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
