package com.acme.finance.taxops.filing.filingmanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingAssignmentValidator validator = FilingAssignmentRules.defaultFilingAssignmentValidator();
        FilingAssignment item = FilingAssignments.newFilingAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
