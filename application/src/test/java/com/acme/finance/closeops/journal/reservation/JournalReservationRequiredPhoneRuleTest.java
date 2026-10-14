package com.acme.finance.closeops.journal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalReservationRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        JournalReservationRequiredPhoneRule rule = new JournalReservationRequiredPhoneRule("journal reservation needs a value");
        JournalReservation item = JournalReservations.newJournalReservation("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
