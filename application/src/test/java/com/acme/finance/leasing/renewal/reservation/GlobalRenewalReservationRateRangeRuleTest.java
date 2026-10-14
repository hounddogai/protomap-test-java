package com.acme.finance.leasing.renewal.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalRenewalReservationRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        GlobalRenewalReservationRateRangeRule rule = new GlobalRenewalReservationRateRangeRule(0.9, 3498.4);
        GlobalRenewalReservation item = GlobalRenewalReservations.newGlobalRenewalReservation("x", "y");
        item.setRate(3499.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
