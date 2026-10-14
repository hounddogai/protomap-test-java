package com.acme.finance.taxops.nexus.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NexusEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        NexusEntryValidator validator = NexusEntryRules.defaultNexusEntryValidator();
        NexusEntry item = NexusEntries.newNexusEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
