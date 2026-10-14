package com.acme.finance.cashmgmt.sweep.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalSweepThresholdRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        SeasonalSweepThresholdRevisionRangeRule rule = new SeasonalSweepThresholdRevisionRangeRule(1000, 3600);
        SeasonalSweepThreshold item = SeasonalSweepThresholds.newSeasonalSweepThreshold("x", "y");
        item.setRevision(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
