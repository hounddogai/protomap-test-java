package com.acme.finance.taxops.withholding.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingReservationRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        WithholdingReservationRevisionRangeRule rule = new WithholdingReservationRevisionRangeRule(255, 255);
        WithholdingReservation item = WithholdingReservations.newWithholdingReservation("x", "y");
        item.setRevision(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
