package com.acme.finance.credit.limitbreach.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingLimitBreachMilestoneTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RollingLimitBreachMilestoneTitleLengthRule rule = new RollingLimitBreachMilestoneTitleLengthRule(80);
        RollingLimitBreachMilestone item = RollingLimitBreachMilestones.newRollingLimitBreachMilestone("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
