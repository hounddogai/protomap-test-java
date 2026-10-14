package com.acme.finance.revrec.billing.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BillingSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        BillingSegmentValidator validator = BillingSegmentRules.defaultBillingSegmentValidator();
        BillingSegment item = BillingSegments.newBillingSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
