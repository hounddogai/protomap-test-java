package com.acme.finance.closeops.reconciliation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveReconciliationReservationRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AdaptiveReconciliationReservationRequiredTitleRule rule = new AdaptiveReconciliationReservationRequiredTitleRule(
                "adaptive reconciliation reservation needs an entry");
        AdaptiveReconciliationReservation item = AdaptiveReconciliationReservations.newAdaptiveReconciliationReservation("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
