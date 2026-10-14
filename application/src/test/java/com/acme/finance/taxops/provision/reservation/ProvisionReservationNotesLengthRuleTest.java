package com.acme.finance.taxops.provision.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ProvisionReservationNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        ProvisionReservationNotesLengthRule rule = new ProvisionReservationNotesLengthRule(86400);
        ProvisionReservation item = ProvisionReservations.newProvisionReservation("x", "y");
        item.setNotes("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
