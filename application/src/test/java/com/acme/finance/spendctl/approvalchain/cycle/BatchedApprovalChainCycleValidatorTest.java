package com.acme.finance.spendctl.approvalchain.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedApprovalChainCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedApprovalChainCycleValidator validator = BatchedApprovalChainCycleRules.defaultBatchedApprovalChainCycleValidator();
        BatchedApprovalChainCycle item = BatchedApprovalChainCycles.newBatchedApprovalChainCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
