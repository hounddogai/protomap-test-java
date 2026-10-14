package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedCreditLineAuditRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        BatchedCreditLineAuditRequiredPhoneRule rule = new BatchedCreditLineAuditRequiredPhoneRule("batched credit line audit needs an entry");
        BatchedCreditLineAudit item = BatchedCreditLineAudits.newBatchedCreditLineAudit("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
