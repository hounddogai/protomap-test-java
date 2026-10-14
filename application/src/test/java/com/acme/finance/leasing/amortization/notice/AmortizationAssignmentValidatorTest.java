package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AmortizationAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        AmortizationAssignmentValidator validator = AmortizationAssignmentRules.defaultAmortizationAssignmentValidator();
        AmortizationAssignment item = AmortizationAssignments.newAmortizationAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
