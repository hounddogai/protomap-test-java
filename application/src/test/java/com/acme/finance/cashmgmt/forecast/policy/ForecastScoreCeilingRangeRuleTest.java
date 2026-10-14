package com.acme.finance.cashmgmt.forecast.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastScoreCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        ForecastScoreCeilingRangeRule rule = new ForecastScoreCeilingRangeRule(8.2, 1566.1);
        ForecastScore item = ForecastScores.newForecastScore("x", "y");
        item.setCeiling(1567.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
