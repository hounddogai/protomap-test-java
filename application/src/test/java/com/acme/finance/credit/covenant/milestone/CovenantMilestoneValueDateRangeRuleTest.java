package com.acme.finance.credit.covenant.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantMilestoneValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        CovenantMilestoneValueDateRangeRule rule = new CovenantMilestoneValueDateRangeRule(32, 120);
        CovenantMilestone item = CovenantMilestones.newCovenantMilestone("x", "y");
        item.setValueDate(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
