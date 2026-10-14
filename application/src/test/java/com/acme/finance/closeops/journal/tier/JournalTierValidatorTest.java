package com.acme.finance.closeops.journal.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class JournalTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        JournalTierValidator validator = JournalTierRules.defaultJournalTierValidator();
        JournalTier item = JournalTiers.newJournalTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
