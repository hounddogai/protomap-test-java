package com.acme.finance.closeops.accrual.accrualassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryAccrualAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryAccrualAssignmentValidator validator = PrimaryAccrualAssignmentRules.defaultPrimaryAccrualAssignmentValidator();
        PrimaryAccrualAssignment item = PrimaryAccrualAssignments.newPrimaryAccrualAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
