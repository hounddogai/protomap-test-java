package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedCreditLineAuditRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedCreditLineAuditRequiredCodeRule rule = new BatchedCreditLineAuditRequiredCodeRule("batched credit line audit needs this field");
        BatchedCreditLineAudit item = BatchedCreditLineAudits.newBatchedCreditLineAudit("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
