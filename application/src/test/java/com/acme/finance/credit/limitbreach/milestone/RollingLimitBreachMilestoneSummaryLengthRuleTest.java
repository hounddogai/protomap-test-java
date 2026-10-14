package com.acme.finance.credit.limitbreach.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingLimitBreachMilestoneSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        RollingLimitBreachMilestoneSummaryLengthRule rule = new RollingLimitBreachMilestoneSummaryLengthRule(255);
        RollingLimitBreachMilestone item = RollingLimitBreachMilestones.newRollingLimitBreachMilestone("x", "y");
        item.setSummary("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
