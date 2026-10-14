package com.acme.finance.closeops.accrual.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualReservationTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        AccrualReservationTaxRateRangeRule rule = new AccrualReservationTaxRateRangeRule(7.4, 1887.4);
        AccrualReservation item = AccrualReservations.newAccrualReservation("x", "y");
        item.setTaxRate(1888.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
