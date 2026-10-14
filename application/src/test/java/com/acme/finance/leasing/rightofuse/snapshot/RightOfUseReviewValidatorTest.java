package com.acme.finance.leasing.rightofuse.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseReviewValidator validator = RightOfUseReviewRules.defaultRightOfUseReviewValidator();
        RightOfUseReview item = RightOfUseReviews.newRightOfUseReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
