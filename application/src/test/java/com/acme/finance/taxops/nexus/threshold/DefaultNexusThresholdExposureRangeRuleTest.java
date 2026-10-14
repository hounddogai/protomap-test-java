package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultNexusThresholdExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        DefaultNexusThresholdExposureRangeRule rule = new DefaultNexusThresholdExposureRangeRule(2.0, 3877.4);
        DefaultNexusThreshold item = DefaultNexusThresholds.newDefaultNexusThreshold("x", "y");
        item.setExposure(3878.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
