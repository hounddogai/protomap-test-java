package com.acme.finance.leasing.amortization.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedAmortizationReservationCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        WeightedAmortizationReservationCapacityRangeRule rule = new WeightedAmortizationReservationCapacityRangeRule(80, 255);
        WeightedAmortizationReservation item = WeightedAmortizationReservations.newWeightedAmortizationReservation("x", "y");
        item.setCapacity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
