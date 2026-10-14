package com.acme.finance.closeops.reconciliation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveReconciliationReservationTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AdaptiveReconciliationReservationTitleLengthRule rule = new AdaptiveReconciliationReservationTitleLengthRule(3600);
        AdaptiveReconciliationReservation item = AdaptiveReconciliationReservations.newAdaptiveReconciliationReservation("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
