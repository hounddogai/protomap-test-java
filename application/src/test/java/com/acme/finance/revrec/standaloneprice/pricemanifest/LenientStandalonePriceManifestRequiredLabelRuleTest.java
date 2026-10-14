package com.acme.finance.revrec.standaloneprice.pricemanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientStandalonePriceManifestRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LenientStandalonePriceManifestRequiredLabelRule rule = new LenientStandalonePriceManifestRequiredLabelRule(
                "lenient standalone price manifest needs this field");
        LenientStandalonePriceManifest item = LenientStandalonePriceManifests.newLenientStandalonePriceManifest("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
