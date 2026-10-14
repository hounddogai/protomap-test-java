package com.acme.finance.revrec.deferral.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralReservationAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        DeferralReservationAmountRangeRule rule = new DeferralReservationAmountRangeRule(5.8, 1161.7);
        DeferralReservation item = DeferralReservations.newDeferralReservation("x", "y");
        item.setAmount(1163.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
