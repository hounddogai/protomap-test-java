package com.acme.finance.revrec.standaloneprice.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryStandalonePriceRequestRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        PrimaryStandalonePriceRequestRegionLengthRule rule = new PrimaryStandalonePriceRequestRegionLengthRule(86400);
        PrimaryStandalonePriceRequest item = PrimaryStandalonePriceRequests.newPrimaryStandalonePriceRequest("x", "y");
        item.setRegion("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
