package com.acme.finance.leasing.rightofuse.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualRightOfUseAuditLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ManualRightOfUseAuditLabelLengthRule rule = new ManualRightOfUseAuditLabelLengthRule(32);
        ManualRightOfUseAudit item = ManualRightOfUseAudits.newManualRightOfUseAudit("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
