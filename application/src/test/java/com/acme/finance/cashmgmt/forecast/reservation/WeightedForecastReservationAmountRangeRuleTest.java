package com.acme.finance.cashmgmt.forecast.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedForecastReservationAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        WeightedForecastReservationAmountRangeRule rule = new WeightedForecastReservationAmountRangeRule(0.9, 253.1);
        WeightedForecastReservation item = WeightedForecastReservations.newWeightedForecastReservation("x", "y");
        item.setAmount(254.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
