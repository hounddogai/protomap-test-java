package com.acme.finance.fpna.scenario.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioExceptionPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        ScenarioExceptionPrincipalRangeRule rule = new ScenarioExceptionPrincipalRangeRule(1.3, 1212.9);
        ScenarioException item = ScenarioExceptions.newScenarioException("x", "y");
        item.setPrincipal(1214.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
