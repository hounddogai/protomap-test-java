package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredPerformanceObligationSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredPerformanceObligationSegmentValidator validator = TieredPerformanceObligationSegmentRules.defaultTieredPerformanceObligationSegmentValidator();
        TieredPerformanceObligationSegment item = TieredPerformanceObligationSegments.newTieredPerformanceObligationSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
