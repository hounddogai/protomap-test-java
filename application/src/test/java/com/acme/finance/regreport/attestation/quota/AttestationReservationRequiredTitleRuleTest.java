package com.acme.finance.regreport.attestation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AttestationReservationRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AttestationReservationRequiredTitleRule rule = new AttestationReservationRequiredTitleRule("attestation reservation needs an entry");
        AttestationReservation item = AttestationReservations.newAttestationReservation("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
