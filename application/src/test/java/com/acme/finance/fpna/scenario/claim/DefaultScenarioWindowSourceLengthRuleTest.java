package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultScenarioWindowSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        DefaultScenarioWindowSourceLengthRule rule = new DefaultScenarioWindowSourceLengthRule(16);
        DefaultScenarioWindow item = DefaultScenarioWindows.newDefaultScenarioWindow("x", "y");
        item.setSource("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
