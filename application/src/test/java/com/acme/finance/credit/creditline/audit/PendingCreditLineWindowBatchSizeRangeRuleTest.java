package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCreditLineWindowBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        PendingCreditLineWindowBatchSizeRangeRule rule = new PendingCreditLineWindowBatchSizeRangeRule(16, 1000);
        PendingCreditLineWindow item = PendingCreditLineWindows.newPendingCreditLineWindow("x", "y");
        item.setBatchSize(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
