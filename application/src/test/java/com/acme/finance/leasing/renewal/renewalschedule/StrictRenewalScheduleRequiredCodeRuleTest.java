package com.acme.finance.leasing.renewal.renewalschedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictRenewalScheduleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictRenewalScheduleRequiredCodeRule rule = new StrictRenewalScheduleRequiredCodeRule("strict renewal schedule needs an entry");
        StrictRenewalSchedule item = StrictRenewalSchedules.newStrictRenewalSchedule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
