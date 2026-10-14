package com.acme.finance.fpna.driver.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalDriverMilestoneBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        RegionalDriverMilestoneBudgetRangeRule rule = new RegionalDriverMilestoneBudgetRangeRule(3.7, 113.8);
        RegionalDriverMilestone item = RegionalDriverMilestones.newRegionalDriverMilestone("x", "y");
        item.setBudget(115.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
