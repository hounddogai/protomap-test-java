package com.acme.finance.investor.capitalcall.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCapitalCallReservationRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        GlobalCapitalCallReservationRequiredLocaleRule rule = new GlobalCapitalCallReservationRequiredLocaleRule("global capital call reservation needs this field");
        GlobalCapitalCallReservation item = GlobalCapitalCallReservations.newGlobalCapitalCallReservation("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
