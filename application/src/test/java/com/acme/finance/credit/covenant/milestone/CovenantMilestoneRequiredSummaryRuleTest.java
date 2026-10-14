package com.acme.finance.credit.covenant.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantMilestoneRequiredSummaryRuleTest {
    @Test
    void flagsABlankSummary() {
        CovenantMilestoneRequiredSummaryRule rule = new CovenantMilestoneRequiredSummaryRule("covenant milestone needs this field");
        CovenantMilestone item = CovenantMilestones.newCovenantMilestone("", "");
        item.setSummary("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
