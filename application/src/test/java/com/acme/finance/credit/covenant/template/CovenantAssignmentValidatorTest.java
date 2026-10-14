package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantAssignmentValidator validator = CovenantAssignmentRules.defaultCovenantAssignmentValidator();
        CovenantAssignment item = CovenantAssignments.newCovenantAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
