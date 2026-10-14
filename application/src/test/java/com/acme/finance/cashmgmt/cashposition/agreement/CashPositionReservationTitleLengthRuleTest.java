package com.acme.finance.cashmgmt.cashposition.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionReservationTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CashPositionReservationTitleLengthRule rule = new CashPositionReservationTitleLengthRule(80);
        CashPositionReservation item = CashPositionReservations.newCashPositionReservation("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
