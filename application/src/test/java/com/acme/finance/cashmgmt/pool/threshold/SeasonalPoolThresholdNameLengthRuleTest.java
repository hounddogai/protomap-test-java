package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalPoolThresholdNameLengthRuleTest {
    @Test
    void flagsALongName() {
        SeasonalPoolThresholdNameLengthRule rule = new SeasonalPoolThresholdNameLengthRule(80);
        SeasonalPoolThreshold item = SeasonalPoolThresholds.newSeasonalPoolThreshold("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
