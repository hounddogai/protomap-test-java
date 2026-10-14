package com.acme.finance.revrec.standaloneprice.pricemanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientStandalonePriceManifestRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        LenientStandalonePriceManifestRegionLengthRule rule = new LenientStandalonePriceManifestRegionLengthRule(16);
        LenientStandalonePriceManifest item = LenientStandalonePriceManifests.newLenientStandalonePriceManifest("x", "y");
        item.setRegion("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
