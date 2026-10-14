package com.acme.finance.spendctl.receipt.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalReceiptReservationInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        GlobalReceiptReservationInterestRateRangeRule rule = new GlobalReceiptReservationInterestRateRangeRule(8.8, 3322.2);
        GlobalReceiptReservation item = GlobalReceiptReservations.newGlobalReceiptReservation("x", "y");
        item.setInterestRate(3323.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
