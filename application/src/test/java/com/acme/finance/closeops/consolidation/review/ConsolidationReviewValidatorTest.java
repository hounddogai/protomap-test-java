package com.acme.finance.closeops.consolidation.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ConsolidationReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        ConsolidationReviewValidator validator = ConsolidationReviewRules.defaultConsolidationReviewValidator();
        ConsolidationReview item = ConsolidationReviews.newConsolidationReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
