package com.acme.finance.taxops.withholding.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingReservationRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        WithholdingReservationRequiredNotesRule rule = new WithholdingReservationRequiredNotesRule("withholding reservation needs a value");
        WithholdingReservation item = WithholdingReservations.newWithholdingReservation("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
