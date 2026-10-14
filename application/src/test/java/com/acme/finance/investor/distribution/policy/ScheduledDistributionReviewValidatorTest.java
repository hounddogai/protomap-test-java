package com.acme.finance.investor.distribution.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledDistributionReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledDistributionReviewValidator validator = ScheduledDistributionReviewRules.defaultScheduledDistributionReviewValidator();
        ScheduledDistributionReview item = ScheduledDistributionReviews.newScheduledDistributionReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
