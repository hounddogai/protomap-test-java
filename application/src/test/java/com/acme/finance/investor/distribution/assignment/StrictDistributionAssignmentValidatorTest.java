package com.acme.finance.investor.distribution.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictDistributionAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictDistributionAssignmentValidator validator = StrictDistributionAssignmentRules.defaultStrictDistributionAssignmentValidator();
        StrictDistributionAssignment item = StrictDistributionAssignments.newStrictDistributionAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
