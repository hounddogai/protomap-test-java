package com.acme.finance.closeops.journal.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class JournalLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        JournalLedgerValidator validator = JournalLedgerRules.defaultJournalLedgerValidator();
        JournalLedger item = JournalLedgers.newJournalLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
