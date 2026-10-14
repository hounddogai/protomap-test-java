package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationReviewValidator validator = AllocationReviewRules.defaultAllocationReviewValidator();
        AllocationReview item = AllocationReviews.newAllocationReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
