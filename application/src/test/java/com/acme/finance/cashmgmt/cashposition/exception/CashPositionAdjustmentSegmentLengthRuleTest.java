package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionAdjustmentSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        CashPositionAdjustmentSegmentLengthRule rule = new CashPositionAdjustmentSegmentLengthRule(120);
        CashPositionAdjustment item = CashPositionAdjustments.newCashPositionAdjustment("x", "y");
        item.setSegment("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
