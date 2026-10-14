package com.acme.finance.fpna.scenario.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingScenarioBundleRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        RollingScenarioBundleRetriesRangeRule rule = new RollingScenarioBundleRetriesRangeRule(80, 255);
        RollingScenarioBundle item = RollingScenarioBundles.newRollingScenarioBundle("x", "y");
        item.setRetries(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
