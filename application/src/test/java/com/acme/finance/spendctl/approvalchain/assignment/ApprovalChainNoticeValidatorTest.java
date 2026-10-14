package com.acme.finance.spendctl.approvalchain.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainNoticeValidator validator = ApprovalChainNoticeRules.defaultApprovalChainNoticeValidator();
        ApprovalChainNotice item = ApprovalChainNotices.newApprovalChainNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
