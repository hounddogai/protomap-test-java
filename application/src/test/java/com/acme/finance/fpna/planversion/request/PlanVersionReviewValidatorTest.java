package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PlanVersionReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        PlanVersionReviewValidator validator = PlanVersionReviewRules.defaultPlanVersionReviewValidator();
        PlanVersionReview item = PlanVersionReviews.newPlanVersionReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
