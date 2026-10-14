package com.acme.finance.cashmgmt.forecast.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientForecastReservationRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LenientForecastReservationRequiredLabelRule rule = new LenientForecastReservationRequiredLabelRule("lenient forecast reservation needs this field");
        LenientForecastReservation item = LenientForecastReservations.newLenientForecastReservation("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
