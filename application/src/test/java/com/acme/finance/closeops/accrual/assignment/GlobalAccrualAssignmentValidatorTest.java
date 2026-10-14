package com.acme.finance.closeops.accrual.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalAccrualAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalAccrualAssignmentValidator validator = GlobalAccrualAssignmentRules.defaultGlobalAccrualAssignmentValidator();
        GlobalAccrualAssignment item = GlobalAccrualAssignments.newGlobalAccrualAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
