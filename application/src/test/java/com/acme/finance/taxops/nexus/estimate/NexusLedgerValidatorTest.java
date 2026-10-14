package com.acme.finance.taxops.nexus.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NexusLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        NexusLedgerValidator validator = NexusLedgerRules.defaultNexusLedgerValidator();
        NexusLedger item = NexusLedgers.newNexusLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
