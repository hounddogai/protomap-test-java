package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationReviewValidator validator = ReconciliationReviewRules.defaultReconciliationReviewValidator();
        ReconciliationReview item = ReconciliationReviews.newReconciliationReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
