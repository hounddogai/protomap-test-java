package com.acme.finance.fpna.scenario.scenariotemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalScenarioVarianceRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        GlobalScenarioVarianceRequiredLabelRule rule = new GlobalScenarioVarianceRequiredLabelRule("global scenario variance needs an entry");
        GlobalScenarioVariance item = GlobalScenarioVariances.newGlobalScenarioVariance("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
