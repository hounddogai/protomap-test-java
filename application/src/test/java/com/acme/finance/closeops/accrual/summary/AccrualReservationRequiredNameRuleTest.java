package com.acme.finance.closeops.accrual.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualReservationRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AccrualReservationRequiredNameRule rule = new AccrualReservationRequiredNameRule("accrual reservation needs an entry");
        AccrualReservation item = AccrualReservations.newAccrualReservation("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
