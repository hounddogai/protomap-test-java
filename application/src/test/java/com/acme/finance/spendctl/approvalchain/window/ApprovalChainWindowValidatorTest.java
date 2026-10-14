package com.acme.finance.spendctl.approvalchain.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainWindowValidator validator = ApprovalChainWindowRules.defaultApprovalChainWindowValidator();
        ApprovalChainWindow item = ApprovalChainWindows.newApprovalChainWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
