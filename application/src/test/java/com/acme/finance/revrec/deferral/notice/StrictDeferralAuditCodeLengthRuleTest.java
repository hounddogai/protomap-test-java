package com.acme.finance.revrec.deferral.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictDeferralAuditCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StrictDeferralAuditCodeLengthRule rule = new StrictDeferralAuditCodeLengthRule(3600);
        StrictDeferralAudit item = StrictDeferralAudits.newStrictDeferralAudit("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
