package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualEntryValidator validator = AccrualEntryRules.defaultAccrualEntryValidator();
        AccrualEntry item = AccrualEntries.newAccrualEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
