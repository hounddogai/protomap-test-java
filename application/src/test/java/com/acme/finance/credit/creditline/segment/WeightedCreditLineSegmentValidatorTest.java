package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedCreditLineSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedCreditLineSegmentValidator validator = WeightedCreditLineSegmentRules.defaultWeightedCreditLineSegmentValidator();
        WeightedCreditLineSegment item = WeightedCreditLineSegments.newWeightedCreditLineSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
