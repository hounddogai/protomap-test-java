package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPurchaseCardAdjustmentRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        BatchedPurchaseCardAdjustmentRequiredChecksumRule rule = new BatchedPurchaseCardAdjustmentRequiredChecksumRule("batched purchase card adjustment needs an entry");
        BatchedPurchaseCardAdjustment item = BatchedPurchaseCardAdjustments.newBatchedPurchaseCardAdjustment("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
