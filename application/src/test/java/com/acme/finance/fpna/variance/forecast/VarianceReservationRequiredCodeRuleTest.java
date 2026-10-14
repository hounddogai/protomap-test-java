package com.acme.finance.fpna.variance.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class VarianceReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        VarianceReservationRequiredCodeRule rule = new VarianceReservationRequiredCodeRule("variance reservation needs a value");
        VarianceReservation item = VarianceReservations.newVarianceReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
