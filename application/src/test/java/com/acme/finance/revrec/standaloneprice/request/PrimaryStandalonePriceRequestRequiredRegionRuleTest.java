package com.acme.finance.revrec.standaloneprice.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryStandalonePriceRequestRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        PrimaryStandalonePriceRequestRequiredRegionRule rule = new PrimaryStandalonePriceRequestRequiredRegionRule("primary standalone price request needs an entry");
        PrimaryStandalonePriceRequest item = PrimaryStandalonePriceRequests.newPrimaryStandalonePriceRequest("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
