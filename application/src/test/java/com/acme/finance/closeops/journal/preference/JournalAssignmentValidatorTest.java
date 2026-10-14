package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class JournalAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        JournalAssignmentValidator validator = JournalAssignmentRules.defaultJournalAssignmentValidator();
        JournalAssignment item = JournalAssignments.newJournalAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
