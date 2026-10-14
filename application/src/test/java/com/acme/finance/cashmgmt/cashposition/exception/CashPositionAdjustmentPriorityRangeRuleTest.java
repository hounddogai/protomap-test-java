package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionAdjustmentPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        CashPositionAdjustmentPriorityRangeRule rule = new CashPositionAdjustmentPriorityRangeRule(32, 3600);
        CashPositionAdjustment item = CashPositionAdjustments.newCashPositionAdjustment("x", "y");
        item.setPriority(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
