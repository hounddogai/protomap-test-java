package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallNoticeBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        CapitalCallNoticeBatchSizeRangeRule rule = new CapitalCallNoticeBatchSizeRangeRule(32, 32);
        CapitalCallNotice item = CapitalCallNotices.newCapitalCallNotice("x", "y");
        item.setBatchSize(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
