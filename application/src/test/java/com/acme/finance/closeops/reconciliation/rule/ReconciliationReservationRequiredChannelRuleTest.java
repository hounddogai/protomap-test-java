package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationReservationRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        ReconciliationReservationRequiredChannelRule rule = new ReconciliationReservationRequiredChannelRule("reconciliation reservation needs a value");
        ReconciliationReservation item = ReconciliationReservations.newReconciliationReservation("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
