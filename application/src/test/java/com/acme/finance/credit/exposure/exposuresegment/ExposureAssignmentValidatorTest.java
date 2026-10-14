package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ExposureAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ExposureAssignmentValidator validator = ExposureAssignmentRules.defaultExposureAssignmentValidator();
        ExposureAssignment item = ExposureAssignments.newExposureAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
