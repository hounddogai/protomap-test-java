package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedAmortizationReservationNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        CappedAmortizationReservationNotesLengthRule rule = new CappedAmortizationReservationNotesLengthRule(1000);
        CappedAmortizationReservation item = CappedAmortizationReservations.newCappedAmortizationReservation("x", "y");
        item.setNotes("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
