package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationReservationChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        ReconciliationReservationChannelLengthRule rule = new ReconciliationReservationChannelLengthRule(16);
        ReconciliationReservation item = ReconciliationReservations.newReconciliationReservation("x", "y");
        item.setChannel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
