package com.acme.finance.cashmgmt.forecast.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedForecastReservationExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        WeightedForecastReservationExternalRefLengthRule rule = new WeightedForecastReservationExternalRefLengthRule(3600);
        WeightedForecastReservation item = WeightedForecastReservations.newWeightedForecastReservation("x", "y");
        item.setExternalRef("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
