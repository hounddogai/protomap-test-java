package com.acme.finance.revrec.standaloneprice.pricemanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientStandalonePriceManifestApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        LenientStandalonePriceManifestApprovalLimitRangeRule rule = new LenientStandalonePriceManifestApprovalLimitRangeRule(6.7, 4155.4);
        LenientStandalonePriceManifest item = LenientStandalonePriceManifests.newLenientStandalonePriceManifest("x", "y");
        item.setApprovalLimit(4156.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
