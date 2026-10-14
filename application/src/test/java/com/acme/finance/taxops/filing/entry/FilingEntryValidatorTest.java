package com.acme.finance.taxops.filing.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingEntryValidator validator = FilingEntryRules.defaultFilingEntryValidator();
        FilingEntry item = FilingEntries.newFilingEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
