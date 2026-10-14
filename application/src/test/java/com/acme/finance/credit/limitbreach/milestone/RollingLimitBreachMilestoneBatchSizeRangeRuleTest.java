package com.acme.finance.credit.limitbreach.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingLimitBreachMilestoneBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        RollingLimitBreachMilestoneBatchSizeRangeRule rule = new RollingLimitBreachMilestoneBatchSizeRangeRule(80, 120);
        RollingLimitBreachMilestone item = RollingLimitBreachMilestones.newRollingLimitBreachMilestone("x", "y");
        item.setBatchSize(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
