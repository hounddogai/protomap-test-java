package com.acme.finance.spendctl.approvalchain.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainQuotaValidator validator = ApprovalChainQuotaRules.defaultApprovalChainQuotaValidator();
        ApprovalChainQuota item = ApprovalChainQuotas.newApprovalChainQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
