package com.acme.finance.leasing.renewal.renewalschedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictRenewalScheduleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        StrictRenewalScheduleLabelLengthRule rule = new StrictRenewalScheduleLabelLengthRule(3600);
        StrictRenewalSchedule item = StrictRenewalSchedules.newStrictRenewalSchedule("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
