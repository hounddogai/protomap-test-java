package com.acme.finance.credit.creditline.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveCreditLineManifestScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        AdaptiveCreditLineManifestScoreRangeRule rule = new AdaptiveCreditLineManifestScoreRangeRule(0.4, 1415.7);
        AdaptiveCreditLineManifest item = AdaptiveCreditLineManifests.newAdaptiveCreditLineManifest("x", "y");
        item.setScore(1417.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
