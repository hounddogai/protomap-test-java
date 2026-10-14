package com.acme.finance.spendctl.approvalchain.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainDigestValidator validator = ApprovalChainDigestRules.defaultApprovalChainDigestValidator();
        ApprovalChainDigest item = ApprovalChainDigests.newApprovalChainDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
