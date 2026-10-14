package com.acme.finance.cashmgmt.cashposition.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictCashPositionReservationCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        StrictCashPositionReservationCreatedAtRangeRule rule = new StrictCashPositionReservationCreatedAtRangeRule(255, 1000);
        StrictCashPositionReservation item = StrictCashPositionReservations.newStrictCashPositionReservation("x", "y");
        item.setCreatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
