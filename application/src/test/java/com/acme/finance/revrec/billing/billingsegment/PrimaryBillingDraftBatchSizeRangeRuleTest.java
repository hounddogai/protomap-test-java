package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryBillingDraftBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        PrimaryBillingDraftBatchSizeRangeRule rule = new PrimaryBillingDraftBatchSizeRangeRule(16, 120);
        PrimaryBillingDraft item = PrimaryBillingDrafts.newPrimaryBillingDraft("x", "y");
        item.setBatchSize(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
