package com.acme.finance.cashmgmt.forecast.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastScorePhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        ForecastScorePhoneLengthRule rule = new ForecastScorePhoneLengthRule(255);
        ForecastScore item = ForecastScores.newForecastScore("x", "y");
        item.setPhone("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
