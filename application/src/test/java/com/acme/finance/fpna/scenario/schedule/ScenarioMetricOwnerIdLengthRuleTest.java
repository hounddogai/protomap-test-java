package com.acme.finance.fpna.scenario.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioMetricOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        ScenarioMetricOwnerIdLengthRule rule = new ScenarioMetricOwnerIdLengthRule(120);
        ScenarioMetric item = ScenarioMetrics.newScenarioMetric("x", "y");
        item.setOwnerId("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
