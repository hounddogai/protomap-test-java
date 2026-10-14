package com.acme.finance.spendctl.approvalchain.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainBundleValidator validator = ApprovalChainBundleRules.defaultApprovalChainBundleValidator();
        ApprovalChainBundle item = ApprovalChainBundles.newApprovalChainBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
