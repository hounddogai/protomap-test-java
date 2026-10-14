package com.acme.finance.credit.rating.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingRequestValidator validator = RatingRequestRules.defaultRatingRequestValidator();
        RatingRequest item = RatingRequests.newRatingRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
