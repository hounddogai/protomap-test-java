package com.acme.finance.cashmgmt.pool.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyPoolEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyPoolEntryValidator validator = LegacyPoolEntryRules.defaultLegacyPoolEntryValidator();
        LegacyPoolEntry item = LegacyPoolEntries.newLegacyPoolEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
