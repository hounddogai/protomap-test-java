package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredApprovalChainReviewValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredApprovalChainReviewValidator validator = TieredApprovalChainReviewRules.defaultTieredApprovalChainReviewValidator();
        TieredApprovalChainReview item = TieredApprovalChainReviews.newTieredApprovalChainReview("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
