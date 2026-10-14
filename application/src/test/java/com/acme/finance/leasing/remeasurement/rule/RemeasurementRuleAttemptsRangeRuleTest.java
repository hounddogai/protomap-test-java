package com.acme.finance.leasing.remeasurement.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementRuleAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        RemeasurementRuleAttemptsRangeRule rule = new RemeasurementRuleAttemptsRangeRule(16, 32);
        RemeasurementRule item = RemeasurementRules.newRemeasurementRule("x", "y");
        item.setAttempts(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
