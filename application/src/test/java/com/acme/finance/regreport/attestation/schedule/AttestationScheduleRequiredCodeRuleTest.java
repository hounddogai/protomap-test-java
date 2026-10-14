package com.acme.finance.regreport.attestation.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationScheduleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AttestationScheduleRequiredCodeRule rule = new AttestationScheduleRequiredCodeRule("attestation schedule needs a value");
        AttestationSchedule item = AttestationSchedules.newAttestationSchedule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
