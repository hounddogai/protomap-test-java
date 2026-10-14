package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationReservationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ReconciliationReservationCodeLengthRule rule = new ReconciliationReservationCodeLengthRule(3600);
        ReconciliationReservation item = ReconciliationReservations.newReconciliationReservation("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
