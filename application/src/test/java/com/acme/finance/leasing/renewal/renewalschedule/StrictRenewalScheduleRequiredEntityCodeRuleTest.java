package com.acme.finance.leasing.renewal.renewalschedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictRenewalScheduleRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        StrictRenewalScheduleRequiredEntityCodeRule rule = new StrictRenewalScheduleRequiredEntityCodeRule("strict renewal schedule needs this field");
        StrictRenewalSchedule item = StrictRenewalSchedules.newStrictRenewalSchedule("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
