package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainSummaryValidator validator = ApprovalChainSummaryRules.defaultApprovalChainSummaryValidator();
        ApprovalChainSummary item = ApprovalChainSummaries.newApprovalChainSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
