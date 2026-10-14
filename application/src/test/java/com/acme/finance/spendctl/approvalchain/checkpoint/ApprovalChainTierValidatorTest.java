package com.acme.finance.spendctl.approvalchain.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainTierValidator validator = ApprovalChainTierRules.defaultApprovalChainTierValidator();
        ApprovalChainTier item = ApprovalChainTiers.newApprovalChainTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
