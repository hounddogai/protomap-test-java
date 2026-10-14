package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPoolBudgetRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        TieredPoolBudgetRequiredRegionRule rule = new TieredPoolBudgetRequiredRegionRule("tiered pool budget needs this field");
        TieredPoolBudget item = TieredPoolBudgets.newTieredPoolBudget("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
