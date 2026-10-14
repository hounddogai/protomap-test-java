package com.acme.finance.investor.capitalcall.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalCapitalCallReservationMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        SeasonalCapitalCallReservationMaximumRangeRule rule = new SeasonalCapitalCallReservationMaximumRangeRule(1.6, 3016.1);
        SeasonalCapitalCallReservation item = SeasonalCapitalCallReservations.newSeasonalCapitalCallReservation("x", "y");
        item.setMaximum(3017.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
