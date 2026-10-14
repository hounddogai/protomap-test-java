package com.acme.finance.investor.nav.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavNoticeRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        NavNoticeRatioRangeRule rule = new NavNoticeRatioRangeRule(4.1, 4807.6);
        NavNotice item = NavNotices.newNavNotice("x", "y");
        item.setRatio(4809.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
