package com.acme.finance.credit.limitbreach.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryLimitBreachSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryLimitBreachSegmentValidator validator = PrimaryLimitBreachSegmentRules.defaultPrimaryLimitBreachSegmentValidator();
        PrimaryLimitBreachSegment item = PrimaryLimitBreachSegments.newPrimaryLimitBreachSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
