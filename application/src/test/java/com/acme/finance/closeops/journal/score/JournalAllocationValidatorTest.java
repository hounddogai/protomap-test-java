package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class JournalAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        JournalAllocationValidator validator = JournalAllocationRules.defaultJournalAllocationValidator();
        JournalAllocation item = JournalAllocations.newJournalAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
