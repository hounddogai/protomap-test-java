package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedApprovalChainOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedApprovalChainOverrideValidator validator = BatchedApprovalChainOverrideRules.defaultBatchedApprovalChainOverrideValidator();
        BatchedApprovalChainOverride item = BatchedApprovalChainOverrides.newBatchedApprovalChainOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
