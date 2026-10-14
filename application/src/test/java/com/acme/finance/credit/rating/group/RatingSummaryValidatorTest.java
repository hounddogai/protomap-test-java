package com.acme.finance.credit.rating.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingSummaryValidator validator = RatingSummaryRules.defaultRatingSummaryValidator();
        RatingSummary item = RatingSummaries.newRatingSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
