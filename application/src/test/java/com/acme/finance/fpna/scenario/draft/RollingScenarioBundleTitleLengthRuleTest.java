package com.acme.finance.fpna.scenario.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingScenarioBundleTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RollingScenarioBundleTitleLengthRule rule = new RollingScenarioBundleTitleLengthRule(255);
        RollingScenarioBundle item = RollingScenarioBundles.newRollingScenarioBundle("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
