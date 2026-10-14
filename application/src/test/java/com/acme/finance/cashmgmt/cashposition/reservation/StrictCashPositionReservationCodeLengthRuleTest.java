package com.acme.finance.cashmgmt.cashposition.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictCashPositionReservationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StrictCashPositionReservationCodeLengthRule rule = new StrictCashPositionReservationCodeLengthRule(80);
        StrictCashPositionReservation item = StrictCashPositionReservations.newStrictCashPositionReservation("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
