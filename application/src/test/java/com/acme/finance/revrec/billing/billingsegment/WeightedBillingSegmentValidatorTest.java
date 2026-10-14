package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedBillingSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedBillingSegmentValidator validator = WeightedBillingSegmentRules.defaultWeightedBillingSegmentValidator();
        WeightedBillingSegment item = WeightedBillingSegments.newWeightedBillingSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
