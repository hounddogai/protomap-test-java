package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedScenarioMilestoneCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CappedScenarioMilestoneCodeLengthRule rule = new CappedScenarioMilestoneCodeLengthRule(1000);
        CappedScenarioMilestone item = CappedScenarioMilestones.newCappedScenarioMilestone("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
