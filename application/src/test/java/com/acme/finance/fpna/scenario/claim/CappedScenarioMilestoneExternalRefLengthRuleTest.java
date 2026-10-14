package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedScenarioMilestoneExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        CappedScenarioMilestoneExternalRefLengthRule rule = new CappedScenarioMilestoneExternalRefLengthRule(32);
        CappedScenarioMilestone item = CappedScenarioMilestones.newCappedScenarioMilestone("x", "y");
        item.setExternalRef("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
