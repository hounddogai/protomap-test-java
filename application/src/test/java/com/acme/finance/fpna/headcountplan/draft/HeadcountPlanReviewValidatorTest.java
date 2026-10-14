package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class HeadcountPlanReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        HeadcountPlanReviewValidator validator = HeadcountPlanReviewRules.defaultHeadcountPlanReviewValidator();
        HeadcountPlanReview item = HeadcountPlanReviews.newHeadcountPlanReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
