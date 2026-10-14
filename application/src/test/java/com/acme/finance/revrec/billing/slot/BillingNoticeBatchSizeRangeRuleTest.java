package com.acme.finance.revrec.billing.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingNoticeBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        BillingNoticeBatchSizeRangeRule rule = new BillingNoticeBatchSizeRangeRule(16, 64);
        BillingNotice item = BillingNotices.newBillingNotice("x", "y");
        item.setBatchSize(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
