package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredPoolBudgetRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        TieredPoolBudgetRegionLengthRule rule = new TieredPoolBudgetRegionLengthRule(3600);
        TieredPoolBudget item = TieredPoolBudgets.newTieredPoolBudget("x", "y");
        item.setRegion("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
