package com.acme.finance.cashmgmt.forecast.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedForecastReservationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WeightedForecastReservationCodeLengthRule rule = new WeightedForecastReservationCodeLengthRule(255);
        WeightedForecastReservation item = WeightedForecastReservations.newWeightedForecastReservation("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
