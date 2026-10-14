package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionAdjustmentRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        CashPositionAdjustmentRequiredSegmentRule rule = new CashPositionAdjustmentRequiredSegmentRule("cash position adjustment needs this field");
        CashPositionAdjustment item = CashPositionAdjustments.newCashPositionAdjustment("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
