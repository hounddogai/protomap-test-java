package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyScenarioRequestUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        LegacyScenarioRequestUnitLengthRule rule = new LegacyScenarioRequestUnitLengthRule(3600);
        LegacyScenarioRequest item = LegacyScenarioRequests.newLegacyScenarioRequest("x", "y");
        item.setUnit("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
