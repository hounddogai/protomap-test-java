package com.acme.finance.closeops.journal.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class JournalReservationVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        JournalReservationVersionRangeRule rule = new JournalReservationVersionRangeRule(16, 32);
        JournalReservation item = JournalReservations.newJournalReservation("x", "y");
        item.setVersion(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
