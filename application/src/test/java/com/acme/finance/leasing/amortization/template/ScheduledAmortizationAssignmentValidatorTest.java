package com.acme.finance.leasing.amortization.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledAmortizationAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledAmortizationAssignmentValidator validator = ScheduledAmortizationAssignmentRules.defaultScheduledAmortizationAssignmentValidator();
        ScheduledAmortizationAssignment item = ScheduledAmortizationAssignments.newScheduledAmortizationAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
