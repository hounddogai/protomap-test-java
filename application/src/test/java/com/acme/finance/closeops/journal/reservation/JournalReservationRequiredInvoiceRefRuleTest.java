package com.acme.finance.closeops.journal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalReservationRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        JournalReservationRequiredInvoiceRefRule rule = new JournalReservationRequiredInvoiceRefRule("journal reservation needs an entry");
        JournalReservation item = JournalReservations.newJournalReservation("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
