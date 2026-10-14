package com.acme.finance.cashmgmt.forecast.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastScoreNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ForecastScoreNameLengthRule rule = new ForecastScoreNameLengthRule(86400);
        ForecastScore item = ForecastScores.newForecastScore("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
