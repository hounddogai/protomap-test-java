package com.acme.finance.revrec.standaloneprice.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StandalonePriceManifestRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        StandalonePriceManifestRequiredCurrencyRule rule = new StandalonePriceManifestRequiredCurrencyRule("standalone price manifest needs an entry");
        StandalonePriceManifest item = StandalonePriceManifests.newStandalonePriceManifest("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
