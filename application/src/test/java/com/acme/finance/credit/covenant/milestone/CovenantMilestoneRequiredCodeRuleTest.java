package com.acme.finance.credit.covenant.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantMilestoneRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CovenantMilestoneRequiredCodeRule rule = new CovenantMilestoneRequiredCodeRule("covenant milestone needs a value");
        CovenantMilestone item = CovenantMilestones.newCovenantMilestone("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
