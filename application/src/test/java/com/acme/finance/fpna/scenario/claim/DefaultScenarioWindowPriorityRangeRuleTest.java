package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultScenarioWindowPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        DefaultScenarioWindowPriorityRangeRule rule = new DefaultScenarioWindowPriorityRangeRule(86400, 86400);
        DefaultScenarioWindow item = DefaultScenarioWindows.newDefaultScenarioWindow("x", "y");
        item.setPriority(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
