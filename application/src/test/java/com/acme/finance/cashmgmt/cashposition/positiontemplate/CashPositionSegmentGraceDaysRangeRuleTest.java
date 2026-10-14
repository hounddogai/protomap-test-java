package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionSegmentGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        CashPositionSegmentGraceDaysRangeRule rule = new CashPositionSegmentGraceDaysRangeRule(255, 86400);
        CashPositionSegment item = CashPositionSegments.newCashPositionSegment("x", "y");
        item.setGraceDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
