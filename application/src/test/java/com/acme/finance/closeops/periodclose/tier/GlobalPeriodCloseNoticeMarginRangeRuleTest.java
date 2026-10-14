package com.acme.finance.closeops.periodclose.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalPeriodCloseNoticeMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        GlobalPeriodCloseNoticeMarginRangeRule rule = new GlobalPeriodCloseNoticeMarginRangeRule(7.2, 4792.8);
        GlobalPeriodCloseNotice item = GlobalPeriodCloseNotices.newGlobalPeriodCloseNotice("x", "y");
        item.setMargin(4794.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
