package com.acme.finance.leasing.amortization.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedAmortizationReservationCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        CappedAmortizationReservationCapacityRangeRule rule = new CappedAmortizationReservationCapacityRangeRule(255, 1000);
        CappedAmortizationReservation item = CappedAmortizationReservations.newCappedAmortizationReservation("x", "y");
        item.setCapacity(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
