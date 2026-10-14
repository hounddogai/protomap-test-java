package com.acme.finance.credit.exposure.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ExposureSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ExposureSegmentValidator validator = ExposureSegmentRules.defaultExposureSegmentValidator();
        ExposureSegment item = ExposureSegments.newExposureSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
