package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCreditLineAuditDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        BatchedCreditLineAuditDiscountRangeRule rule = new BatchedCreditLineAuditDiscountRangeRule(0.2, 196.7);
        BatchedCreditLineAudit item = BatchedCreditLineAudits.newBatchedCreditLineAudit("x", "y");
        item.setDiscount(198.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
