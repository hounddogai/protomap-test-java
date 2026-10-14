package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionSegmentRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CashPositionSegmentRequiredNameRule rule = new CashPositionSegmentRequiredNameRule("cash position segment needs an entry");
        CashPositionSegment item = CashPositionSegments.newCashPositionSegment("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
