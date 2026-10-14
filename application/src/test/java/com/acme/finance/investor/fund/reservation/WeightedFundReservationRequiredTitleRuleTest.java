package com.acme.finance.investor.fund.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedFundReservationRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        WeightedFundReservationRequiredTitleRule rule = new WeightedFundReservationRequiredTitleRule("weighted fund reservation needs an entry");
        WeightedFundReservation item = WeightedFundReservations.newWeightedFundReservation("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
