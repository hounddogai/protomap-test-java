package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedAmortizationReservationRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        CappedAmortizationReservationRequiredNotesRule rule = new CappedAmortizationReservationRequiredNotesRule("capped amortization reservation needs a value");
        CappedAmortizationReservation item = CappedAmortizationReservations.newCappedAmortizationReservation("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
