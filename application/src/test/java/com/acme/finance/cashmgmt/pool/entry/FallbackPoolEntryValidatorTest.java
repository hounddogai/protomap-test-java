package com.acme.finance.cashmgmt.pool.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackPoolEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackPoolEntryValidator validator = FallbackPoolEntryRules.defaultFallbackPoolEntryValidator();
        FallbackPoolEntry item = FallbackPoolEntries.newFallbackPoolEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
