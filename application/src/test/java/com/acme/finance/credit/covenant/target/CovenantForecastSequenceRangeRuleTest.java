package com.acme.finance.credit.covenant.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantForecastSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        CovenantForecastSequenceRangeRule rule = new CovenantForecastSequenceRangeRule(1000, 1000);
        CovenantForecast item = CovenantForecasts.newCovenantForecast("x", "y");
        item.setSequence(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
