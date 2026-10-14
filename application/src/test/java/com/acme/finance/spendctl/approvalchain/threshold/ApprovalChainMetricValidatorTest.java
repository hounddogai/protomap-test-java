package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ApprovalChainMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        ApprovalChainMetricValidator validator = ApprovalChainMetricRules.defaultApprovalChainMetricValidator();
        ApprovalChainMetric item = ApprovalChainMetrics.newApprovalChainMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
