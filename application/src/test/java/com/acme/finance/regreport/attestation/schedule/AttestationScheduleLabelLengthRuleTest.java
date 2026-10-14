package com.acme.finance.regreport.attestation.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationScheduleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AttestationScheduleLabelLengthRule rule = new AttestationScheduleLabelLengthRule(86400);
        AttestationSchedule item = AttestationSchedules.newAttestationSchedule("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
