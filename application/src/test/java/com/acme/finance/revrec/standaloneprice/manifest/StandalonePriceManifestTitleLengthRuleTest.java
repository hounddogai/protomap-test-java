package com.acme.finance.revrec.standaloneprice.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceManifestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        StandalonePriceManifestTitleLengthRule rule = new StandalonePriceManifestTitleLengthRule(80);
        StandalonePriceManifest item = StandalonePriceManifests.newStandalonePriceManifest("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
