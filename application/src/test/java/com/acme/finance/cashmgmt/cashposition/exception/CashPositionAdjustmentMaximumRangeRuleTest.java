package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionAdjustmentMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        CashPositionAdjustmentMaximumRangeRule rule = new CashPositionAdjustmentMaximumRangeRule(9.0, 309.4);
        CashPositionAdjustment item = CashPositionAdjustments.newCashPositionAdjustment("x", "y");
        item.setMaximum(310.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
