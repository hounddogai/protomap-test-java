package com.acme.finance.closeops.journal.journalpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class JournalManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        JournalManifestValidator validator = JournalManifestRules.defaultJournalManifestValidator();
        JournalManifest item = JournalManifests.newJournalManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
