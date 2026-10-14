package com.acme.finance.credit.creditline.lineplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineAuditCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CreditLineAuditCodeLengthRule rule = new CreditLineAuditCodeLengthRule(64);
        CreditLineAudit item = CreditLineAudits.newCreditLineAudit("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
