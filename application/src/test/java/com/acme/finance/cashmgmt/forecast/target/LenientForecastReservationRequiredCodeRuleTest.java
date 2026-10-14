package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientForecastReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientForecastReservationRequiredCodeRule rule = new LenientForecastReservationRequiredCodeRule("lenient forecast reservation needs this field");
        LenientForecastReservation item = LenientForecastReservations.newLenientForecastReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
