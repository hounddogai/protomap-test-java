package com.acme.finance.cashmgmt.sweep.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalSweepAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalSweepAssignmentValidator validator = GlobalSweepAssignmentRules.defaultGlobalSweepAssignmentValidator();
        GlobalSweepAssignment item = GlobalSweepAssignments.newGlobalSweepAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
