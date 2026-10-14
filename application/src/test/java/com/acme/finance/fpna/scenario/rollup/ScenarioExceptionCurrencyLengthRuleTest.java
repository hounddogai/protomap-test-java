package com.acme.finance.fpna.scenario.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioExceptionCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        ScenarioExceptionCurrencyLengthRule rule = new ScenarioExceptionCurrencyLengthRule(32);
        ScenarioException item = ScenarioExceptions.newScenarioException("x", "y");
        item.setCurrency("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
