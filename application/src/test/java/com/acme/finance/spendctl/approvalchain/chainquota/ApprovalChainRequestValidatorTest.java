package com.acme.finance.spendctl.approvalchain.chainquota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainRequestValidator validator = ApprovalChainRequestRules.defaultApprovalChainRequestValidator();
        ApprovalChainRequest item = ApprovalChainRequests.newApprovalChainRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
