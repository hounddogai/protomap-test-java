package com.acme.finance.revrec.deferral.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictDeferralAuditRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        StrictDeferralAuditRequiredTimezoneRule rule = new StrictDeferralAuditRequiredTimezoneRule("strict deferral audit needs a value");
        StrictDeferralAudit item = StrictDeferralAudits.newStrictDeferralAudit("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
