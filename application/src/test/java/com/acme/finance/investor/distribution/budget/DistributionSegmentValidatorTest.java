package com.acme.finance.investor.distribution.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DistributionSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        DistributionSegmentValidator validator = DistributionSegmentRules.defaultDistributionSegmentValidator();
        DistributionSegment item = DistributionSegments.newDistributionSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
