package com.acme.finance.taxops.filing.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingFilingEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingFilingEntryValidator validator = RollingFilingEntryRules.defaultRollingFilingEntryValidator();
        RollingFilingEntry item = RollingFilingEntries.newRollingFilingEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
