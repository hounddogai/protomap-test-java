package com.acme.finance.credit.limitbreach.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachMilestoneLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LimitBreachMilestoneLabelLengthRule rule = new LimitBreachMilestoneLabelLengthRule(80);
        LimitBreachMilestone item = LimitBreachMilestones.newLimitBreachMilestone("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
