package com.acme.finance.taxops.withholding.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingReservationRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        WithholdingReservationRequiredNameRule rule = new WithholdingReservationRequiredNameRule("withholding reservation needs this field");
        WithholdingReservation item = WithholdingReservations.newWithholdingReservation("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
