package com.acme.finance.revrec.deferral.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictDeferralAuditBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        StrictDeferralAuditBookingDateRangeRule rule = new StrictDeferralAuditBookingDateRangeRule(120, 86400);
        StrictDeferralAudit item = StrictDeferralAudits.newStrictDeferralAudit("x", "y");
        item.setBookingDate(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
