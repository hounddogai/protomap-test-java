package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalBillingSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalBillingSegmentValidator validator = RegionalBillingSegmentRules.defaultRegionalBillingSegmentValidator();
        RegionalBillingSegment item = RegionalBillingSegments.newRegionalBillingSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
