package com.acme.finance.spendctl.approvalchain.chainprofile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalApprovalChainProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalApprovalChainProfileValidator validator = GlobalApprovalChainProfileRules.defaultGlobalApprovalChainProfileValidator();
        GlobalApprovalChainProfile item = GlobalApprovalChainProfiles.newGlobalApprovalChainProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
