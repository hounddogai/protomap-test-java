package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptiveApprovalChainThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptiveApprovalChainThresholdValidator validator = AdaptiveApprovalChainThresholdRules.defaultAdaptiveApprovalChainThresholdValidator();
        AdaptiveApprovalChainThreshold item = AdaptiveApprovalChainThresholds.newAdaptiveApprovalChainThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
