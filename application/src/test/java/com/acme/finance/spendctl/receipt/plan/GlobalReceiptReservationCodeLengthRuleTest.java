package com.acme.finance.spendctl.receipt.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalReceiptReservationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        GlobalReceiptReservationCodeLengthRule rule = new GlobalReceiptReservationCodeLengthRule(120);
        GlobalReceiptReservation item = GlobalReceiptReservations.newGlobalReceiptReservation("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
