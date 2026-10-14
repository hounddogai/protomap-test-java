package com.acme.finance.credit.covenant.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantMilestoneRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CovenantMilestoneRequiredLabelRule rule = new CovenantMilestoneRequiredLabelRule("covenant milestone needs a value");
        CovenantMilestone item = CovenantMilestones.newCovenantMilestone("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
