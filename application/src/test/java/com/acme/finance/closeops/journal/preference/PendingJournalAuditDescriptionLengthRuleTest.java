package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingJournalAuditDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        PendingJournalAuditDescriptionLengthRule rule = new PendingJournalAuditDescriptionLengthRule(64);
        PendingJournalAudit item = PendingJournalAudits.newPendingJournalAudit("x", "y");
        item.setDescription("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
