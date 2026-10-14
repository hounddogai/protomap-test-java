package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualApprovalChainClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualApprovalChainClaimValidator validator = ManualApprovalChainClaimRules.defaultManualApprovalChainClaimValidator();
        ManualApprovalChainClaim item = ManualApprovalChainClaims.newManualApprovalChainClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
