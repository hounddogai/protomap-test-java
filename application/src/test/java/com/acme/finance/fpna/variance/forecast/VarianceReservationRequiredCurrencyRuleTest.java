package com.acme.finance.fpna.variance.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceReservationRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        VarianceReservationRequiredCurrencyRule rule = new VarianceReservationRequiredCurrencyRule("variance reservation needs an entry");
        VarianceReservation item = VarianceReservations.newVarianceReservation("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
