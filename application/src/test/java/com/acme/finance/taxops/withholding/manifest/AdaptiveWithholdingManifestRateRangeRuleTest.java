package com.acme.finance.taxops.withholding.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveWithholdingManifestRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        AdaptiveWithholdingManifestRateRangeRule rule = new AdaptiveWithholdingManifestRateRangeRule(6.7, 1134.1);
        AdaptiveWithholdingManifest item = AdaptiveWithholdingManifests.newAdaptiveWithholdingManifest("x", "y");
        item.setRate(1135.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
