package com.acme.finance.credit.covenant.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCovenantNoticeDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        BatchedCovenantNoticeDiscountRangeRule rule = new BatchedCovenantNoticeDiscountRangeRule(7.2, 1964.8);
        BatchedCovenantNotice item = BatchedCovenantNotices.newBatchedCovenantNotice("x", "y");
        item.setDiscount(1966.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
