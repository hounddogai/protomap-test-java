package com.acme.finance.cashmgmt.sweep.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalSweepThresholdVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        SeasonalSweepThresholdVersionRangeRule rule = new SeasonalSweepThresholdVersionRangeRule(16, 16);
        SeasonalSweepThreshold item = SeasonalSweepThresholds.newSeasonalSweepThreshold("x", "y");
        item.setVersion(17);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
