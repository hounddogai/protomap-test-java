package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultScenarioWindowRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        DefaultScenarioWindowRequiredSourceRule rule = new DefaultScenarioWindowRequiredSourceRule("default scenario window needs this field");
        DefaultScenarioWindow item = DefaultScenarioWindows.newDefaultScenarioWindow("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
