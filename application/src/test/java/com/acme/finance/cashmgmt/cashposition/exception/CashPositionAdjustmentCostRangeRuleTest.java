package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionAdjustmentCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        CashPositionAdjustmentCostRangeRule rule = new CashPositionAdjustmentCostRangeRule(6.1, 323.5);
        CashPositionAdjustment item = CashPositionAdjustments.newCashPositionAdjustment("x", "y");
        item.setCost(325.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
