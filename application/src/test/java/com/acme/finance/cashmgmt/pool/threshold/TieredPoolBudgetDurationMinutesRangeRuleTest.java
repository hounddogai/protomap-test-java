package com.acme.finance.cashmgmt.pool.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredPoolBudgetDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        TieredPoolBudgetDurationMinutesRangeRule rule = new TieredPoolBudgetDurationMinutesRangeRule(16, 32);
        TieredPoolBudget item = TieredPoolBudgets.newTieredPoolBudget("x", "y");
        item.setDurationMinutes(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
