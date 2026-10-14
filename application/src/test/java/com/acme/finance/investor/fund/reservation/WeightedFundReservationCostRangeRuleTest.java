package com.acme.finance.investor.fund.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedFundReservationCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        WeightedFundReservationCostRangeRule rule = new WeightedFundReservationCostRangeRule(3.3, 1187.8);
        WeightedFundReservation item = WeightedFundReservations.newWeightedFundReservation("x", "y");
        item.setCost(1189.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
