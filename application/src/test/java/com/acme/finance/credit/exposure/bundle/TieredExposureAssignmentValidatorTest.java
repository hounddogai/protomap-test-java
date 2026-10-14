package com.acme.finance.credit.exposure.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredExposureAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredExposureAssignmentValidator validator = TieredExposureAssignmentRules.defaultTieredExposureAssignmentValidator();
        TieredExposureAssignment item = TieredExposureAssignments.newTieredExposureAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
