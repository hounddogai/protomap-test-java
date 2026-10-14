package com.acme.finance.credit.limitbreach.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachMilestoneRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LimitBreachMilestoneRequiredLabelRule rule = new LimitBreachMilestoneRequiredLabelRule("limit breach milestone needs an entry");
        LimitBreachMilestone item = LimitBreachMilestones.newLimitBreachMilestone("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
