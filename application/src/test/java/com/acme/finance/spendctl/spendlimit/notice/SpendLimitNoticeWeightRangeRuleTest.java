package com.acme.finance.spendctl.spendlimit.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitNoticeWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        SpendLimitNoticeWeightRangeRule rule = new SpendLimitNoticeWeightRangeRule(8.8, 728.6);
        SpendLimitNotice item = SpendLimitNotices.newSpendLimitNotice("x", "y");
        item.setWeight(730.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
