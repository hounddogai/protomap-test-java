package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseAuditCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RightOfUseAuditCodeLengthRule rule = new RightOfUseAuditCodeLengthRule(32);
        RightOfUseAudit item = RightOfUseAudits.newRightOfUseAudit("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
