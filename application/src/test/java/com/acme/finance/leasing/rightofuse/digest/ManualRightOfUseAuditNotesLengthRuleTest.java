package com.acme.finance.leasing.rightofuse.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualRightOfUseAuditNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        ManualRightOfUseAuditNotesLengthRule rule = new ManualRightOfUseAuditNotesLengthRule(64);
        ManualRightOfUseAudit item = ManualRightOfUseAudits.newManualRightOfUseAudit("x", "y");
        item.setNotes("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
