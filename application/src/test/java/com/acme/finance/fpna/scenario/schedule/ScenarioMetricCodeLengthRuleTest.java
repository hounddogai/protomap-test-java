package com.acme.finance.fpna.scenario.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScenarioMetricCodeLengthRule rule = new ScenarioMetricCodeLengthRule(86400);
        ScenarioMetric item = ScenarioMetrics.newScenarioMetric("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
