package com.acme.finance.leasing.renewal.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalRenewalReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalRenewalReservationRequiredCodeRule rule = new GlobalRenewalReservationRequiredCodeRule("global renewal reservation needs a value");
        GlobalRenewalReservation item = GlobalRenewalReservations.newGlobalRenewalReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
