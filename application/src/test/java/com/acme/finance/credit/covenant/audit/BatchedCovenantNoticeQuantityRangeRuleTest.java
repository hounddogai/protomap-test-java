package com.acme.finance.credit.covenant.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCovenantNoticeQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        BatchedCovenantNoticeQuantityRangeRule rule = new BatchedCovenantNoticeQuantityRangeRule(255, 86400);
        BatchedCovenantNotice item = BatchedCovenantNotices.newBatchedCovenantNotice("x", "y");
        item.setQuantity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
