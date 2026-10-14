package com.acme.finance.investor.distribution.distributionsnapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientDistributionManifestDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        LenientDistributionManifestDiscountRangeRule rule = new LenientDistributionManifestDiscountRangeRule(5.1, 1433.6);
        LenientDistributionManifest item = LenientDistributionManifests.newLenientDistributionManifest("x", "y");
        item.setDiscount(1435.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
