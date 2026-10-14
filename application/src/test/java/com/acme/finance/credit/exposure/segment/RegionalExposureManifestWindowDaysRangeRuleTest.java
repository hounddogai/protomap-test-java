package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalExposureManifestWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        RegionalExposureManifestWindowDaysRangeRule rule = new RegionalExposureManifestWindowDaysRangeRule(32, 80);
        RegionalExposureManifest item = RegionalExposureManifests.newRegionalExposureManifest("x", "y");
        item.setWindowDays(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
