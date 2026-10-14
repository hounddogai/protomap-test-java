package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalPoolThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalPoolThresholdRequiredCodeRule rule = new SeasonalPoolThresholdRequiredCodeRule("seasonal pool threshold needs a value");
        SeasonalPoolThreshold item = SeasonalPoolThresholds.newSeasonalPoolThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
