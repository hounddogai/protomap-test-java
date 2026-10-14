package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingReceiptReservationAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        RollingReceiptReservationAmountRangeRule rule = new RollingReceiptReservationAmountRangeRule(7.5, 1192.5);
        RollingReceiptReservation item = RollingReceiptReservations.newRollingReceiptReservation("x", "y");
        item.setAmount(1194.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
