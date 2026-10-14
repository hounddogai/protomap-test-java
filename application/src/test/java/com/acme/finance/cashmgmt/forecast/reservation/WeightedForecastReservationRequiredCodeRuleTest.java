package com.acme.finance.cashmgmt.forecast.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedForecastReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedForecastReservationRequiredCodeRule rule = new WeightedForecastReservationRequiredCodeRule("weighted forecast reservation needs an entry");
        WeightedForecastReservation item = WeightedForecastReservations.newWeightedForecastReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
