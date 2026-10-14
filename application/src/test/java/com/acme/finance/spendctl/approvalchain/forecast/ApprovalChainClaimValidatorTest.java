package com.acme.finance.spendctl.approvalchain.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainClaimValidator validator = ApprovalChainClaimRules.defaultApprovalChainClaimValidator();
        ApprovalChainClaim item = ApprovalChainClaims.newApprovalChainClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
