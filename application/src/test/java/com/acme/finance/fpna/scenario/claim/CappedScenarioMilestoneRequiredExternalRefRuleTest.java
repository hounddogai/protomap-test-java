package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedScenarioMilestoneRequiredExternalRefRuleTest {
    @Test
    void flagsABlankExternalRef() {
        CappedScenarioMilestoneRequiredExternalRefRule rule = new CappedScenarioMilestoneRequiredExternalRefRule("capped scenario milestone needs an entry");
        CappedScenarioMilestone item = CappedScenarioMilestones.newCappedScenarioMilestone("", "");
        item.setExternalRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
