package com.acme.finance.revrec.standaloneprice.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryStandalonePriceRequestGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        PrimaryStandalonePriceRequestGraceDaysRangeRule rule = new PrimaryStandalonePriceRequestGraceDaysRangeRule(32, 255);
        PrimaryStandalonePriceRequest item = PrimaryStandalonePriceRequests.newPrimaryStandalonePriceRequest("x", "y");
        item.setGraceDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
