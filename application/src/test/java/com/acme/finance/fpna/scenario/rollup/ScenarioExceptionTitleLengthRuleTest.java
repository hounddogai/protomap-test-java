package com.acme.finance.fpna.scenario.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioExceptionTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ScenarioExceptionTitleLengthRule rule = new ScenarioExceptionTitleLengthRule(80);
        ScenarioException item = ScenarioExceptions.newScenarioException("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
