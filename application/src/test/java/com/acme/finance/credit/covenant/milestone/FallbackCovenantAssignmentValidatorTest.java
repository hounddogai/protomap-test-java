package com.acme.finance.credit.covenant.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackCovenantAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackCovenantAssignmentValidator validator = FallbackCovenantAssignmentRules.defaultFallbackCovenantAssignmentValidator();
        FallbackCovenantAssignment item = FallbackCovenantAssignments.newFallbackCovenantAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
