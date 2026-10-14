package com.acme.finance.fpna.scenario.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioMetricCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        ScenarioMetricCapacityRangeRule rule = new ScenarioMetricCapacityRangeRule(32, 32);
        ScenarioMetric item = ScenarioMetrics.newScenarioMetric("x", "y");
        item.setCapacity(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
