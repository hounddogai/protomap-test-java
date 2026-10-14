package com.acme.finance.fpna.scenario.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveScenarioScheduleFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        AdaptiveScenarioScheduleFxRateRangeRule rule = new AdaptiveScenarioScheduleFxRateRangeRule(4.3, 1322.1);
        AdaptiveScenarioSchedule item = AdaptiveScenarioSchedules.newAdaptiveScenarioSchedule("x", "y");
        item.setFxRate(1323.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
