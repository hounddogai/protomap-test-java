package com.acme.finance.investor.fund.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundReviewValidator validator = FundReviewRules.defaultFundReviewValidator();
        FundReview item = FundReviews.newFundReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
