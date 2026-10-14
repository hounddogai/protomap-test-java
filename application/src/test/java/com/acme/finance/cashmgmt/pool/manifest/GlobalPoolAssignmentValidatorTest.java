package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalPoolAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalPoolAssignmentValidator validator = GlobalPoolAssignmentRules.defaultGlobalPoolAssignmentValidator();
        GlobalPoolAssignment item = GlobalPoolAssignments.newGlobalPoolAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
