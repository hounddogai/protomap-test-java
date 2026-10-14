package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultScenarioWindowRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DefaultScenarioWindowRequiredCodeRule rule = new DefaultScenarioWindowRequiredCodeRule("default scenario window needs this field");
        DefaultScenarioWindow item = DefaultScenarioWindows.newDefaultScenarioWindow("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
