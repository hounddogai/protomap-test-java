package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingJournalAuditRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        PendingJournalAuditRequiredDescriptionRule rule = new PendingJournalAuditRequiredDescriptionRule("pending journal audit needs this field");
        PendingJournalAudit item = PendingJournalAudits.newPendingJournalAudit("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
