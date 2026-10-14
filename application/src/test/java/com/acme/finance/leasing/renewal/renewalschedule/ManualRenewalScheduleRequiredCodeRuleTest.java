package com.acme.finance.leasing.renewal.renewalschedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualRenewalScheduleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ManualRenewalScheduleRequiredCodeRule rule = new ManualRenewalScheduleRequiredCodeRule("manual renewal schedule needs this field");
        ManualRenewalSchedule item = ManualRenewalSchedules.newManualRenewalSchedule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
