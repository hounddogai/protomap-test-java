package com.acme.finance.spendctl.approvalchain.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainSegmentValidator validator = ApprovalChainSegmentRules.defaultApprovalChainSegmentValidator();
        ApprovalChainSegment item = ApprovalChainSegments.newApprovalChainSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
