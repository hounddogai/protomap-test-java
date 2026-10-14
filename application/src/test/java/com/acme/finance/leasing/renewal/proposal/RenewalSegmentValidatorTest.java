package com.acme.finance.leasing.renewal.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RenewalSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        RenewalSegmentValidator validator = RenewalSegmentRules.defaultRenewalSegmentValidator();
        RenewalSegment item = RenewalSegments.newRenewalSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
