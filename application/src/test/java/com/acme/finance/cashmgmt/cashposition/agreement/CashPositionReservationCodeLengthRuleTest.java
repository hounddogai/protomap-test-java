package com.acme.finance.cashmgmt.cashposition.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionReservationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CashPositionReservationCodeLengthRule rule = new CashPositionReservationCodeLengthRule(3600);
        CashPositionReservation item = CashPositionReservations.newCashPositionReservation("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
