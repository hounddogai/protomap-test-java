package com.acme.finance.cashmgmt.pool.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingPoolRuleWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        PendingPoolRuleWindowDaysRangeRule rule = new PendingPoolRuleWindowDaysRangeRule(64, 255);
        PendingPoolRule item = PendingPoolRules.newPendingPoolRule("x", "y");
        item.setWindowDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
