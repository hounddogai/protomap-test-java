package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientForecastReservationRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        LenientForecastReservationRequiredTimezoneRule rule = new LenientForecastReservationRequiredTimezoneRule("lenient forecast reservation needs an entry");
        LenientForecastReservation item = LenientForecastReservations.newLenientForecastReservation("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
