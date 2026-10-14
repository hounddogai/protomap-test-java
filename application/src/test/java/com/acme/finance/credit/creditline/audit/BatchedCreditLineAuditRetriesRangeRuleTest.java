package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCreditLineAuditRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        BatchedCreditLineAuditRetriesRangeRule rule = new BatchedCreditLineAuditRetriesRangeRule(32, 80);
        BatchedCreditLineAudit item = BatchedCreditLineAudits.newBatchedCreditLineAudit("x", "y");
        item.setRetries(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
