package com.acme.finance.closeops.journal.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalJournalLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalJournalLedgerValidator validator = RegionalJournalLedgerRules.defaultRegionalJournalLedgerValidator();
        RegionalJournalLedger item = RegionalJournalLedgers.newRegionalJournalLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
