package com.acme.finance.regreport.statutoryreturn.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LegacyStatutoryReturnReservationRequiredCodeRule rule = new LegacyStatutoryReturnReservationRequiredCodeRule(
                "legacy statutory return reservation needs a value");
        LegacyStatutoryReturnReservation item = LegacyStatutoryReturnReservations.newLegacyStatutoryReturnReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
