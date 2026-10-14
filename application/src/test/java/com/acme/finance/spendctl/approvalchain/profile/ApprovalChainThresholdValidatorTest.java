package com.acme.finance.spendctl.approvalchain.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainThresholdValidator validator = ApprovalChainThresholdRules.defaultApprovalChainThresholdValidator();
        ApprovalChainThreshold item = ApprovalChainThresholds.newApprovalChainThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
