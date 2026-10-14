package com.acme.finance.regreport.filing.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingAuditNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        FilingAuditNotesLengthRule rule = new FilingAuditNotesLengthRule(120);
        FilingAudit item = FilingAudits.newFilingAudit("x", "y");
        item.setNotes("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
