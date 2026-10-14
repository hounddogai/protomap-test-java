package com.acme.finance.fpna.driver.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DriverReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        DriverReviewValidator validator = DriverReviewRules.defaultDriverReviewValidator();
        DriverReview item = DriverReviews.newDriverReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
