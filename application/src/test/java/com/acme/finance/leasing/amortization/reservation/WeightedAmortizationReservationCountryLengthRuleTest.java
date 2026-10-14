package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedAmortizationReservationCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        WeightedAmortizationReservationCountryLengthRule rule = new WeightedAmortizationReservationCountryLengthRule(32);
        WeightedAmortizationReservation item = WeightedAmortizationReservations.newWeightedAmortizationReservation("x", "y");
        item.setCountry("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
