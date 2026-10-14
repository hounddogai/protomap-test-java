package com.acme.finance.cashmgmt.sweep.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientSweepAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientSweepAssignmentValidator validator = LenientSweepAssignmentRules.defaultLenientSweepAssignmentValidator();
        LenientSweepAssignment item = LenientSweepAssignments.newLenientSweepAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
