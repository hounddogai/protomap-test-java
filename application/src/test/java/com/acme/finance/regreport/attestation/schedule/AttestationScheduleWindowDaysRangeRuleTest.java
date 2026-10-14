package com.acme.finance.regreport.attestation.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationScheduleWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        AttestationScheduleWindowDaysRangeRule rule = new AttestationScheduleWindowDaysRangeRule(3600, 86400);
        AttestationSchedule item = AttestationSchedules.newAttestationSchedule("x", "y");
        item.setWindowDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
