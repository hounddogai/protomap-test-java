package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedAmortizationReservationAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        CappedAmortizationReservationAmountRangeRule rule = new CappedAmortizationReservationAmountRangeRule(7.2, 1028.6);
        CappedAmortizationReservation item = CappedAmortizationReservations.newCappedAmortizationReservation("x", "y");
        item.setAmount(1030.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
