package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientForecastReservationTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        LenientForecastReservationTimezoneLengthRule rule = new LenientForecastReservationTimezoneLengthRule(80);
        LenientForecastReservation item = LenientForecastReservations.newLenientForecastReservation("x", "y");
        item.setTimezone("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
