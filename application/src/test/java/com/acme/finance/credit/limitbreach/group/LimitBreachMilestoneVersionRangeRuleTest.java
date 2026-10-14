package com.acme.finance.credit.limitbreach.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachMilestoneVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        LimitBreachMilestoneVersionRangeRule rule = new LimitBreachMilestoneVersionRangeRule(80, 1000);
        LimitBreachMilestone item = LimitBreachMilestones.newLimitBreachMilestone("x", "y");
        item.setVersion(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
