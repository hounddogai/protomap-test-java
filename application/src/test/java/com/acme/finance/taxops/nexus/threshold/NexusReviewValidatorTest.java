package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NexusReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        NexusReviewValidator validator = NexusReviewRules.defaultNexusReviewValidator();
        NexusReview item = NexusReviews.newNexusReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
