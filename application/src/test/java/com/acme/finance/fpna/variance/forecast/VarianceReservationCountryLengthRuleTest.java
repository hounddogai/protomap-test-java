package com.acme.finance.fpna.variance.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceReservationCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        VarianceReservationCountryLengthRule rule = new VarianceReservationCountryLengthRule(3600);
        VarianceReservation item = VarianceReservations.newVarianceReservation("x", "y");
        item.setCountry("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
