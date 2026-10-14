package com.acme.finance.investor.capitalcall.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalCapitalCallReservationStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        SeasonalCapitalCallReservationStartsAtRangeRule rule = new SeasonalCapitalCallReservationStartsAtRangeRule(16, 64);
        SeasonalCapitalCallReservation item = SeasonalCapitalCallReservations.newSeasonalCapitalCallReservation("x", "y");
        item.setStartsAt(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
