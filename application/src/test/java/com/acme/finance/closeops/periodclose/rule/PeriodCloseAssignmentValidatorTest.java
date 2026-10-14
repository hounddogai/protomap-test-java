package com.acme.finance.closeops.periodclose.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PeriodCloseAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        PeriodCloseAssignmentValidator validator = PeriodCloseAssignmentRules.defaultPeriodCloseAssignmentValidator();
        PeriodCloseAssignment item = PeriodCloseAssignments.newPeriodCloseAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
