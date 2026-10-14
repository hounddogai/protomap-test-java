package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionSegmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CashPositionSegmentTitleLengthRule rule = new CashPositionSegmentTitleLengthRule(16);
        CashPositionSegment item = CashPositionSegments.newCashPositionSegment("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
