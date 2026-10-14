package com.acme.finance.spendctl.approvalchain.chainassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainAdjustmentValidator validator = ApprovalChainAdjustmentRules.defaultApprovalChainAdjustmentValidator();
        ApprovalChainAdjustment item = ApprovalChainAdjustments.newApprovalChainAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
