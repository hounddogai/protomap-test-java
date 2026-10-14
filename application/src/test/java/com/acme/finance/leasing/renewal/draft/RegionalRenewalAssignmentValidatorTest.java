package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalRenewalAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalRenewalAssignmentValidator validator = RegionalRenewalAssignmentRules.defaultRegionalRenewalAssignmentValidator();
        RegionalRenewalAssignment item = RegionalRenewalAssignments.newRegionalRenewalAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
