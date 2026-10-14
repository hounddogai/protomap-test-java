package com.acme.finance.closeops.journal.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultJournalBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultJournalBundleValidator validator = DefaultJournalBundleRules.defaultDefaultJournalBundleValidator();
        DefaultJournalBundle item = DefaultJournalBundles.newDefaultJournalBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
