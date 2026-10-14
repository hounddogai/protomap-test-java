package com.acme.finance.closeops.journal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalReservationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        JournalReservationCodeLengthRule rule = new JournalReservationCodeLengthRule(120);
        JournalReservation item = JournalReservations.newJournalReservation("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
