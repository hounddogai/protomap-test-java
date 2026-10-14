package com.acme.finance.revrec.deferral.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralAuditRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        DeferralAuditRequiredTitleRule rule = new DeferralAuditRequiredTitleRule("deferral audit needs an entry");
        DeferralAudit item = DeferralAudits.newDeferralAudit("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
