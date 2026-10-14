package com.acme.finance.closeops.accrual.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualReservationWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        AccrualReservationWeightRangeRule rule = new AccrualReservationWeightRangeRule(3.4, 4600.1);
        AccrualReservation item = AccrualReservations.newAccrualReservation("x", "y");
        item.setWeight(4601.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
