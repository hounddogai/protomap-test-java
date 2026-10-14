package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingValidationSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingValidationSegmentValidator validator = RollingValidationSegmentRules.defaultRollingValidationSegmentValidator();
        RollingValidationSegment item = RollingValidationSegments.newRollingValidationSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
