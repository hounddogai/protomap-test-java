package com.acme.finance.cashmgmt.cashposition.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictCashPositionReservationLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        StrictCashPositionReservationLabelLengthRule rule = new StrictCashPositionReservationLabelLengthRule(3600);
        StrictCashPositionReservation item = StrictCashPositionReservations.newStrictCashPositionReservation("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
