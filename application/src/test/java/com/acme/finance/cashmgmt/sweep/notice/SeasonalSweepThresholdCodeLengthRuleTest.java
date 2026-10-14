package com.acme.finance.cashmgmt.sweep.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalSweepThresholdCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SeasonalSweepThresholdCodeLengthRule rule = new SeasonalSweepThresholdCodeLengthRule(120);
        SeasonalSweepThreshold item = SeasonalSweepThresholds.newSeasonalSweepThreshold("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
