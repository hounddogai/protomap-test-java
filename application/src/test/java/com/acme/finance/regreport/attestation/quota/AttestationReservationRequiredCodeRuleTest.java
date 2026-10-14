package com.acme.finance.regreport.attestation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AttestationReservationRequiredCodeRule rule = new AttestationReservationRequiredCodeRule("attestation reservation needs an entry");
        AttestationReservation item = AttestationReservations.newAttestationReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
