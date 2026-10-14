package com.acme.finance.fpna.variance.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceReservationRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        VarianceReservationRequiredCountryRule rule = new VarianceReservationRequiredCountryRule("variance reservation needs this field");
        VarianceReservation item = VarianceReservations.newVarianceReservation("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
