package com.acme.finance.closeops.reconciliation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultReconciliationDigestBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        DefaultReconciliationDigestBatchSizeRangeRule rule = new DefaultReconciliationDigestBatchSizeRangeRule(86400, 86400);
        DefaultReconciliationDigest item = DefaultReconciliationDigests.newDefaultReconciliationDigest("x", "y");
        item.setBatchSize(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
