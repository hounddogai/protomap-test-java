package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedAmortizationReservationTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        WeightedAmortizationReservationTitleLengthRule rule = new WeightedAmortizationReservationTitleLengthRule(1000);
        WeightedAmortizationReservation item = WeightedAmortizationReservations.newWeightedAmortizationReservation("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
