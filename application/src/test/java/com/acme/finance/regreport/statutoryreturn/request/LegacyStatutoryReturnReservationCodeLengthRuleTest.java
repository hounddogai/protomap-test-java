package com.acme.finance.regreport.statutoryreturn.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnReservationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyStatutoryReturnReservationCodeLengthRule rule = new LegacyStatutoryReturnReservationCodeLengthRule(3600);
        LegacyStatutoryReturnReservation item = LegacyStatutoryReturnReservations.newLegacyStatutoryReturnReservation("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
