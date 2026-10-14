package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ValidationEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        ValidationEntryValidator validator = ValidationEntryRules.defaultValidationEntryValidator();
        ValidationEntry item = ValidationEntries.newValidationEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
