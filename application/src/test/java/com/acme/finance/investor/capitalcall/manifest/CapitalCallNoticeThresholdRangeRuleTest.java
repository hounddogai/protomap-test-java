package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallNoticeThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        CapitalCallNoticeThresholdRangeRule rule = new CapitalCallNoticeThresholdRangeRule(8.0, 477.1);
        CapitalCallNotice item = CapitalCallNotices.newCapitalCallNotice("x", "y");
        item.setThreshold(478.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
