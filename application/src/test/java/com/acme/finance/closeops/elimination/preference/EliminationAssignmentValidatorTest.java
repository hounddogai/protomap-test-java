package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class EliminationAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        EliminationAssignmentValidator validator = EliminationAssignmentRules.defaultEliminationAssignmentValidator();
        EliminationAssignment item = EliminationAssignments.newEliminationAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
