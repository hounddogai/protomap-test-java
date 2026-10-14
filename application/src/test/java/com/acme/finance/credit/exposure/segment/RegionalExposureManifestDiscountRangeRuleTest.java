package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalExposureManifestDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        RegionalExposureManifestDiscountRangeRule rule = new RegionalExposureManifestDiscountRangeRule(1.3, 3128.0);
        RegionalExposureManifest item = RegionalExposureManifests.newRegionalExposureManifest("x", "y");
        item.setDiscount(3129.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
