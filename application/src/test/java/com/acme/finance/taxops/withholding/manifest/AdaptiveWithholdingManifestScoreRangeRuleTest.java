package com.acme.finance.taxops.withholding.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveWithholdingManifestScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        AdaptiveWithholdingManifestScoreRangeRule rule = new AdaptiveWithholdingManifestScoreRangeRule(6.3, 3457.2);
        AdaptiveWithholdingManifest item = AdaptiveWithholdingManifests.newAdaptiveWithholdingManifest("x", "y");
        item.setScore(3458.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
