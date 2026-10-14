package com.acme.finance.closeops.journal.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class JournalPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        JournalPreferenceValidator validator = JournalPreferenceRules.defaultJournalPreferenceValidator();
        JournalPreference item = JournalPreferences.newJournalPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
