package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualWindowCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        AccrualWindowCostRangeRule rule = new AccrualWindowCostRangeRule(6.4, 2411.1);
        AccrualWindow item = AccrualWindows.newAccrualWindow("x", "y");
        item.setCost(2412.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
