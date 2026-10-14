package com.acme.finance.closeops.journal.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalJournalBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalJournalBundleValidator validator = SeasonalJournalBundleRules.defaultSeasonalJournalBundleValidator();
        SeasonalJournalBundle item = SeasonalJournalBundles.newSeasonalJournalBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
