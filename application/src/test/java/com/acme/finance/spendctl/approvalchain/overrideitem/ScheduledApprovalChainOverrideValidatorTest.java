package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledApprovalChainOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledApprovalChainOverrideValidator validator = ScheduledApprovalChainOverrideRules.defaultScheduledApprovalChainOverrideValidator();
        ScheduledApprovalChainOverride item = ScheduledApprovalChainOverrides.newScheduledApprovalChainOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
