package com.acme.finance.leasing.renewal.renewalschedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualRenewalScheduleExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        ManualRenewalScheduleExternalRefLengthRule rule = new ManualRenewalScheduleExternalRefLengthRule(255);
        ManualRenewalSchedule item = ManualRenewalSchedules.newManualRenewalSchedule("x", "y");
        item.setExternalRef("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
