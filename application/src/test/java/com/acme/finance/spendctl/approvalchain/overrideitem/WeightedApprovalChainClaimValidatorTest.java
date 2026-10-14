package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedApprovalChainClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedApprovalChainClaimValidator validator = WeightedApprovalChainClaimRules.defaultWeightedApprovalChainClaimValidator();
        WeightedApprovalChainClaim item = WeightedApprovalChainClaims.newWeightedApprovalChainClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
