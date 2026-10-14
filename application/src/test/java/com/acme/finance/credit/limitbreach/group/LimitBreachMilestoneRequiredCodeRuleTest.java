package com.acme.finance.credit.limitbreach.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachMilestoneRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LimitBreachMilestoneRequiredCodeRule rule = new LimitBreachMilestoneRequiredCodeRule("limit breach milestone needs an entry");
        LimitBreachMilestone item = LimitBreachMilestones.newLimitBreachMilestone("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
