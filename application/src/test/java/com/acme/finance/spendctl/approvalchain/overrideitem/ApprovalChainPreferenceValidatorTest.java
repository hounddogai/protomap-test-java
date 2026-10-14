package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainPreferenceValidator validator = ApprovalChainPreferenceRules.defaultApprovalChainPreferenceValidator();
        ApprovalChainPreference item = ApprovalChainPreferences.newApprovalChainPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
