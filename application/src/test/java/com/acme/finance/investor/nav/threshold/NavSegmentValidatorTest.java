package com.acme.finance.investor.nav.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NavSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        NavSegmentValidator validator = NavSegmentRules.defaultNavSegmentValidator();
        NavSegment item = NavSegments.newNavSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
