package com.acme.finance.revrec.deferral.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictDeferralAuditTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        StrictDeferralAuditTimezoneLengthRule rule = new StrictDeferralAuditTimezoneLengthRule(16);
        StrictDeferralAudit item = StrictDeferralAudits.newStrictDeferralAudit("x", "y");
        item.setTimezone("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
