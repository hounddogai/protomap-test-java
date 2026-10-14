package com.acme.finance.leasing.renewal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalRenewalReservationLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        GlobalRenewalReservationLabelLengthRule rule = new GlobalRenewalReservationLabelLengthRule(120);
        GlobalRenewalReservation item = GlobalRenewalReservations.newGlobalRenewalReservation("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
