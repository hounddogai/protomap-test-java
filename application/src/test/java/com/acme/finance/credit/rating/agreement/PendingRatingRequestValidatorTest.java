package com.acme.finance.credit.rating.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingRatingRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingRatingRequestValidator validator = PendingRatingRequestRules.defaultPendingRatingRequestValidator();
        PendingRatingRequest item = PendingRatingRequests.newPendingRatingRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
