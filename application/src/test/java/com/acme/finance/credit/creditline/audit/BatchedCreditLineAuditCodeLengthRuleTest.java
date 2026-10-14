package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedCreditLineAuditCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedCreditLineAuditCodeLengthRule rule = new BatchedCreditLineAuditCodeLengthRule(32);
        BatchedCreditLineAudit item = BatchedCreditLineAudits.newBatchedCreditLineAudit("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
