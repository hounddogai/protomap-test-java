package com.acme.finance.revrec.deferral.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralAuditRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DeferralAuditRequiredCodeRule rule = new DeferralAuditRequiredCodeRule("deferral audit needs a value");
        DeferralAudit item = DeferralAudits.newDeferralAudit("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
