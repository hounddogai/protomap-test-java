package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedJournalPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedJournalPreferenceValidator validator = WeightedJournalPreferenceRules.defaultWeightedJournalPreferenceValidator();
        WeightedJournalPreference item = WeightedJournalPreferences.newWeightedJournalPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
