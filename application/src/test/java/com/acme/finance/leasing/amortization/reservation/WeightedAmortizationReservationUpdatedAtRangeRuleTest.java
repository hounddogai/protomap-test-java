package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedAmortizationReservationUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        WeightedAmortizationReservationUpdatedAtRangeRule rule = new WeightedAmortizationReservationUpdatedAtRangeRule(120, 3600);
        WeightedAmortizationReservation item = WeightedAmortizationReservations.newWeightedAmortizationReservation("x", "y");
        item.setUpdatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
