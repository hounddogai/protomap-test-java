package com.acme.finance.closeops.accrual.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualReservationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AccrualReservationCodeLengthRule rule = new AccrualReservationCodeLengthRule(32);
        AccrualReservation item = AccrualReservations.newAccrualReservation("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
