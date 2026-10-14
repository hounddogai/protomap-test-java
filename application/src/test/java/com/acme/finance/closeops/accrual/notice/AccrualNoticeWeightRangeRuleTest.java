package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualNoticeWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        AccrualNoticeWeightRangeRule rule = new AccrualNoticeWeightRangeRule(3.1, 1876.8);
        AccrualNotice item = AccrualNotices.newAccrualNotice("x", "y");
        item.setWeight(1878.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
