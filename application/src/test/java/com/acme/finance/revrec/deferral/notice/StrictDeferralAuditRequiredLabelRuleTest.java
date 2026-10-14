package com.acme.finance.revrec.deferral.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictDeferralAuditRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        StrictDeferralAuditRequiredLabelRule rule = new StrictDeferralAuditRequiredLabelRule("strict deferral audit needs an entry");
        StrictDeferralAudit item = StrictDeferralAudits.newStrictDeferralAudit("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
