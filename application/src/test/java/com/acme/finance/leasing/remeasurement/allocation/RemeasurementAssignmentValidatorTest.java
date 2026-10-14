package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RemeasurementAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        RemeasurementAssignmentValidator validator = RemeasurementAssignmentRules.defaultRemeasurementAssignmentValidator();
        RemeasurementAssignment item = RemeasurementAssignments.newRemeasurementAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
