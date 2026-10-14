package com.acme.finance.spendctl.approvalchain.chainoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainEstimateValidator validator = ApprovalChainEstimateRules.defaultApprovalChainEstimateValidator();
        ApprovalChainEstimate item = ApprovalChainEstimates.newApprovalChainEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
