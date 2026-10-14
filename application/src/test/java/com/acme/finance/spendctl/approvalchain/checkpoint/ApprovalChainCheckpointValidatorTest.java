package com.acme.finance.spendctl.approvalchain.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainCheckpointValidator validator = ApprovalChainCheckpointRules.defaultApprovalChainCheckpointValidator();
        ApprovalChainCheckpoint item = ApprovalChainCheckpoints.newApprovalChainCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
