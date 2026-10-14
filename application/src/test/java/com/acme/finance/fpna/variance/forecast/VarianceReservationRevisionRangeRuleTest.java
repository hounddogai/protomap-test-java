package com.acme.finance.fpna.variance.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceReservationRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        VarianceReservationRevisionRangeRule rule = new VarianceReservationRevisionRangeRule(32, 86400);
        VarianceReservation item = VarianceReservations.newVarianceReservation("x", "y");
        item.setRevision(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
