package com.acme.finance.investor.fund.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedFundReservationTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        WeightedFundReservationTitleLengthRule rule = new WeightedFundReservationTitleLengthRule(120);
        WeightedFundReservation item = WeightedFundReservations.newWeightedFundReservation("x", "y");
        item.setTitle("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
