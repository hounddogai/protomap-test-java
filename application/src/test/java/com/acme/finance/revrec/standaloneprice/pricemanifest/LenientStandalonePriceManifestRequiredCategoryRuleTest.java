package com.acme.finance.revrec.standaloneprice.pricemanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientStandalonePriceManifestRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        LenientStandalonePriceManifestRequiredCategoryRule rule = new LenientStandalonePriceManifestRequiredCategoryRule(
                "lenient standalone price manifest needs a value");
        LenientStandalonePriceManifest item = LenientStandalonePriceManifests.newLenientStandalonePriceManifest("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
