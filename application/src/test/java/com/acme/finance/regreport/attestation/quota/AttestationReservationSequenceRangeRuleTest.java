package com.acme.finance.regreport.attestation.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AttestationReservationSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        AttestationReservationSequenceRangeRule rule = new AttestationReservationSequenceRangeRule(64, 255);
        AttestationReservation item = AttestationReservations.newAttestationReservation("x", "y");
        item.setSequence(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
