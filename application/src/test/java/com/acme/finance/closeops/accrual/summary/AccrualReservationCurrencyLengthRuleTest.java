package com.acme.finance.closeops.accrual.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualReservationCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        AccrualReservationCurrencyLengthRule rule = new AccrualReservationCurrencyLengthRule(80);
        AccrualReservation item = AccrualReservations.newAccrualReservation("x", "y");
        item.setCurrency("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
