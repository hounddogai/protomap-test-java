package com.acme.finance.fpna.scenario.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalScenarioRollupPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        GlobalScenarioRollupPhoneLengthRule rule = new GlobalScenarioRollupPhoneLengthRule(16);
        GlobalScenarioRollup item = GlobalScenarioRollups.newGlobalScenarioRollup("x", "y");
        item.setPhone("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
