package com.acme.finance.investor.fund.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedFundReservationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WeightedFundReservationCodeLengthRule rule = new WeightedFundReservationCodeLengthRule(1000);
        WeightedFundReservation item = WeightedFundReservations.newWeightedFundReservation("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
