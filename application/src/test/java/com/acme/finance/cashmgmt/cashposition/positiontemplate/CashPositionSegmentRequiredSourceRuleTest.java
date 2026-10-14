package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionSegmentRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        CashPositionSegmentRequiredSourceRule rule = new CashPositionSegmentRequiredSourceRule("cash position segment needs a value");
        CashPositionSegment item = CashPositionSegments.newCashPositionSegment("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
