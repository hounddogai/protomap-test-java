package com.acme.finance.taxops.withholding.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingReservationLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        WithholdingReservationLimitRangeRule rule = new WithholdingReservationLimitRangeRule(255, 1000);
        WithholdingReservation item = WithholdingReservations.newWithholdingReservation("x", "y");
        item.setLimit(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
