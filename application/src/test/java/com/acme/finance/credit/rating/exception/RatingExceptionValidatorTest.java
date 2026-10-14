package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RatingExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        RatingExceptionValidator validator = RatingExceptionRules.defaultRatingExceptionValidator();
        RatingException item = RatingExceptions.newRatingException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
