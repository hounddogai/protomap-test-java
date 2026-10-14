package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionSegmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CashPositionSegmentRequiredTitleRule rule = new CashPositionSegmentRequiredTitleRule("cash position segment needs this field");
        CashPositionSegment item = CashPositionSegments.newCashPositionSegment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
