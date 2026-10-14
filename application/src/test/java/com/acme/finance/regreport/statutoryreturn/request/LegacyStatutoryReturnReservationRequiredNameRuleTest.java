package com.acme.finance.regreport.statutoryreturn.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyStatutoryReturnReservationRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LegacyStatutoryReturnReservationRequiredNameRule rule = new LegacyStatutoryReturnReservationRequiredNameRule(
                "legacy statutory return reservation needs this field");
        LegacyStatutoryReturnReservation item = LegacyStatutoryReturnReservations.newLegacyStatutoryReturnReservation("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
