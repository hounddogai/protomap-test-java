package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalScenarioRollupUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        GlobalScenarioRollupUnitLengthRule rule = new GlobalScenarioRollupUnitLengthRule(255);
        GlobalScenarioRollup item = GlobalScenarioRollups.newGlobalScenarioRollup("x", "y");
        item.setUnit("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
