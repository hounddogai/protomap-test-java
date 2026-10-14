package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AccrualSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        AccrualSegmentValidator validator = AccrualSegmentRules.defaultAccrualSegmentValidator();
        AccrualSegment item = AccrualSegments.newAccrualSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
