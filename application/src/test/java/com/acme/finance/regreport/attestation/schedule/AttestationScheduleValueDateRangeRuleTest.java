package com.acme.finance.regreport.attestation.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationScheduleValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        AttestationScheduleValueDateRangeRule rule = new AttestationScheduleValueDateRangeRule(16, 32);
        AttestationSchedule item = AttestationSchedules.newAttestationSchedule("x", "y");
        item.setValueDate(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
