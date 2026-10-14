package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseAuditRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RightOfUseAuditRequiredCodeRule rule = new RightOfUseAuditRequiredCodeRule("right of use audit needs a value");
        RightOfUseAudit item = RightOfUseAudits.newRightOfUseAudit("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
