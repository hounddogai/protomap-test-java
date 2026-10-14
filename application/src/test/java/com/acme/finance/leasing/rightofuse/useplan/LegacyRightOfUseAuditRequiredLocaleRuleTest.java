package com.acme.finance.leasing.rightofuse.useplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyRightOfUseAuditRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        LegacyRightOfUseAuditRequiredLocaleRule rule = new LegacyRightOfUseAuditRequiredLocaleRule("legacy right of use audit needs a value");
        LegacyRightOfUseAudit item = LegacyRightOfUseAudits.newLegacyRightOfUseAudit("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
