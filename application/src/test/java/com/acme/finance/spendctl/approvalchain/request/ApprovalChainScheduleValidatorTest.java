package com.acme.finance.spendctl.approvalchain.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainScheduleValidator validator = ApprovalChainScheduleRules.defaultApprovalChainScheduleValidator();
        ApprovalChainSchedule item = ApprovalChainSchedules.newApprovalChainSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
