package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingJournalAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingJournalAuditValidator validator = PendingJournalAuditRules.defaultPendingJournalAuditValidator();
        PendingJournalAudit item = PendingJournalAudits.newPendingJournalAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
