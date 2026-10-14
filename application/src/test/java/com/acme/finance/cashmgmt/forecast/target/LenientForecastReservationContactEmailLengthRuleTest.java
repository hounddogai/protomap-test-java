package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientForecastReservationContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        LenientForecastReservationContactEmailLengthRule rule = new LenientForecastReservationContactEmailLengthRule(255);
        LenientForecastReservation item = LenientForecastReservations.newLenientForecastReservation("x", "y");
        item.setContactEmail("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
