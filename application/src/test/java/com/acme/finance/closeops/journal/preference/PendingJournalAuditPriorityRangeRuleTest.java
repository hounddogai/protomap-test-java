package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingJournalAuditPriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        PendingJournalAuditPriorityRangeRule rule = new PendingJournalAuditPriorityRangeRule(16, 16);
        PendingJournalAudit item = PendingJournalAudits.newPendingJournalAudit("x", "y");
        item.setPriority(17);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
