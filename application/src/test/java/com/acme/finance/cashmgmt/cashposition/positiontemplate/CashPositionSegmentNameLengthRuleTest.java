package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionSegmentNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CashPositionSegmentNameLengthRule rule = new CashPositionSegmentNameLengthRule(1000);
        CashPositionSegment item = CashPositionSegments.newCashPositionSegment("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
