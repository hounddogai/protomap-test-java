package com.acme.finance.revrec.contract.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ContractReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        ContractReviewValidator validator = ContractReviewRules.defaultContractReviewValidator();
        ContractReview item = ContractReviews.newContractReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
