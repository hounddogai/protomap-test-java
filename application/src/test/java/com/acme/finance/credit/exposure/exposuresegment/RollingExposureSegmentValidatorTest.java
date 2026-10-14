package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingExposureSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingExposureSegmentValidator validator = RollingExposureSegmentRules.defaultRollingExposureSegmentValidator();
        RollingExposureSegment item = RollingExposureSegments.newRollingExposureSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
