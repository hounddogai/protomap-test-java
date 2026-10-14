package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingReceiptReservationTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RollingReceiptReservationTitleLengthRule rule = new RollingReceiptReservationTitleLengthRule(32);
        RollingReceiptReservation item = RollingReceiptReservations.newRollingReceiptReservation("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
