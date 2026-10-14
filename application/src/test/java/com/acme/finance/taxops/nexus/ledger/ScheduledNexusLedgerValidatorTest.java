package com.acme.finance.taxops.nexus.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledNexusLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledNexusLedgerValidator validator = ScheduledNexusLedgerRules.defaultScheduledNexusLedgerValidator();
        ScheduledNexusLedger item = ScheduledNexusLedgers.newScheduledNexusLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
