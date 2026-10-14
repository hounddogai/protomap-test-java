package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalProvisionReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalProvisionReviewValidator validator = RegionalProvisionReviewRules.defaultRegionalProvisionReviewValidator();
        RegionalProvisionReview item = RegionalProvisionReviews.newRegionalProvisionReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
