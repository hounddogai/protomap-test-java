package com.acme.finance.revrec.deferral.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralAuditCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DeferralAuditCodeLengthRule rule = new DeferralAuditCodeLengthRule(16);
        DeferralAudit item = DeferralAudits.newDeferralAudit("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
