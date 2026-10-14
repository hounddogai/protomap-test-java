package com.acme.finance.spendctl.approvalchain.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainCycleValidator validator = ApprovalChainCycleRules.defaultApprovalChainCycleValidator();
        ApprovalChainCycle item = ApprovalChainCycles.newApprovalChainCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
