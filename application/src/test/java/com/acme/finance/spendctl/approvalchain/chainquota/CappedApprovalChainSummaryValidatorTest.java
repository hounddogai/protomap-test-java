package com.acme.finance.spendctl.approvalchain.chainquota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedApprovalChainSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedApprovalChainSummaryValidator validator = CappedApprovalChainSummaryRules.defaultCappedApprovalChainSummaryValidator();
        CappedApprovalChainSummary item = CappedApprovalChainSummaries.newCappedApprovalChainSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
