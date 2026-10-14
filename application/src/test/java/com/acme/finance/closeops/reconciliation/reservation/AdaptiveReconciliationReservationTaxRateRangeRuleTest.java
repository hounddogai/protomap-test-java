package com.acme.finance.closeops.reconciliation.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveReconciliationReservationTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        AdaptiveReconciliationReservationTaxRateRangeRule rule = new AdaptiveReconciliationReservationTaxRateRangeRule(3.0, 987.1);
        AdaptiveReconciliationReservation item = AdaptiveReconciliationReservations.newAdaptiveReconciliationReservation("x", "y");
        item.setTaxRate(988.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
