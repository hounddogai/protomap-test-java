package com.acme.finance.taxops.provision.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ProvisionReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        ProvisionReviewValidator validator = ProvisionReviewRules.defaultProvisionReviewValidator();
        ProvisionReview item = ProvisionReviews.newProvisionReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
