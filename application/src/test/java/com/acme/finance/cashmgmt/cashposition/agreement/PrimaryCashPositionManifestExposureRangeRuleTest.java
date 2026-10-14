package com.acme.finance.cashmgmt.cashposition.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryCashPositionManifestExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        PrimaryCashPositionManifestExposureRangeRule rule = new PrimaryCashPositionManifestExposureRangeRule(9.2, 2959.7);
        PrimaryCashPositionManifest item = PrimaryCashPositionManifests.newPrimaryCashPositionManifest("x", "y");
        item.setExposure(2961.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
