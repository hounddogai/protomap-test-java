package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledCreditLineManifestThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        ScheduledCreditLineManifestThresholdRangeRule rule = new ScheduledCreditLineManifestThresholdRangeRule(0.5, 1421.6);
        ScheduledCreditLineManifest item = ScheduledCreditLineManifests.newScheduledCreditLineManifest("x", "y");
        item.setThreshold(1423.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
