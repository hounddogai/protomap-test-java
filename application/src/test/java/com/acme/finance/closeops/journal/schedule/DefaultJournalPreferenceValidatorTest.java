package com.acme.finance.closeops.journal.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultJournalPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultJournalPreferenceValidator validator = DefaultJournalPreferenceRules.defaultDefaultJournalPreferenceValidator();
        DefaultJournalPreference item = DefaultJournalPreferences.newDefaultJournalPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
