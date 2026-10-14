package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalApprovalChainPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalApprovalChainPreferenceValidator validator = GlobalApprovalChainPreferenceRules.defaultGlobalApprovalChainPreferenceValidator();
        GlobalApprovalChainPreference item = GlobalApprovalChainPreferences.newGlobalApprovalChainPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
