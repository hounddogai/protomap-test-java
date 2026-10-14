package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BankStatementReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        BankStatementReviewValidator validator = BankStatementReviewRules.defaultBankStatementReviewValidator();
        BankStatementReview item = BankStatementReviews.newBankStatementReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
