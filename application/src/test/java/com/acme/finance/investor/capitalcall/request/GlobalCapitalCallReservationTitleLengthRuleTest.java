package com.acme.finance.investor.capitalcall.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCapitalCallReservationTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        GlobalCapitalCallReservationTitleLengthRule rule = new GlobalCapitalCallReservationTitleLengthRule(3600);
        GlobalCapitalCallReservation item = GlobalCapitalCallReservations.newGlobalCapitalCallReservation("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
