package com.acme.finance.leasing.rightofuse.useplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyRightOfUseAuditRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LegacyRightOfUseAuditRequiredCodeRule rule = new LegacyRightOfUseAuditRequiredCodeRule("legacy right of use audit needs a value");
        LegacyRightOfUseAudit item = LegacyRightOfUseAudits.newLegacyRightOfUseAudit("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
