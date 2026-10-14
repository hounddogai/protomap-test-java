package com.acme.finance.fpna.scenario.scenariotemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalScenarioVarianceRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        GlobalScenarioVarianceRequiredCurrencyRule rule = new GlobalScenarioVarianceRequiredCurrencyRule("global scenario variance needs a value");
        GlobalScenarioVariance item = GlobalScenarioVariances.newGlobalScenarioVariance("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
