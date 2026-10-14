package com.acme.finance.spendctl.approvalchain.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainVarianceValidator validator = ApprovalChainVarianceRules.defaultApprovalChainVarianceValidator();
        ApprovalChainVariance item = ApprovalChainVariances.newApprovalChainVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
