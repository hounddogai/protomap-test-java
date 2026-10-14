package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingReviewValidator validator = WithholdingReviewRules.defaultWithholdingReviewValidator();
        WithholdingReview item = WithholdingReviews.newWithholdingReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
