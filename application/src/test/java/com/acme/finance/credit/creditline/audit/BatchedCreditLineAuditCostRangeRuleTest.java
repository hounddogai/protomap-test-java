package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedCreditLineAuditCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        BatchedCreditLineAuditCostRangeRule rule = new BatchedCreditLineAuditCostRangeRule(8.4, 4319.9);
        BatchedCreditLineAudit item = BatchedCreditLineAudits.newBatchedCreditLineAudit("x", "y");
        item.setCost(4321.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
