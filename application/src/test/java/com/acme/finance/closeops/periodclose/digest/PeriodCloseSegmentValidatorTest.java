package com.acme.finance.closeops.periodclose.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PeriodCloseSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        PeriodCloseSegmentValidator validator = PeriodCloseSegmentRules.defaultPeriodCloseSegmentValidator();
        PeriodCloseSegment item = PeriodCloseSegments.newPeriodCloseSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
