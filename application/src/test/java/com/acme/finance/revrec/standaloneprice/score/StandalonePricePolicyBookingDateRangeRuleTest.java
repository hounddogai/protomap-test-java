package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePricePolicyBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        StandalonePricePolicyBookingDateRangeRule rule = new StandalonePricePolicyBookingDateRangeRule(255, 3600);
        StandalonePricePolicy item = StandalonePricePolicies.newStandalonePricePolicy("x", "y");
        item.setBookingDate(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
