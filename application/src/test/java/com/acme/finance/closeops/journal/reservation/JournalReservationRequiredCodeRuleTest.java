package com.acme.finance.closeops.journal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        JournalReservationRequiredCodeRule rule = new JournalReservationRequiredCodeRule("journal reservation needs an entry");
        JournalReservation item = JournalReservations.newJournalReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
