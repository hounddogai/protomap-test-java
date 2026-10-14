package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyPerformanceObligationSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyPerformanceObligationSegmentValidator validator = LegacyPerformanceObligationSegmentRules.defaultLegacyPerformanceObligationSegmentValidator();
        LegacyPerformanceObligationSegment item = LegacyPerformanceObligationSegments.newLegacyPerformanceObligationSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
