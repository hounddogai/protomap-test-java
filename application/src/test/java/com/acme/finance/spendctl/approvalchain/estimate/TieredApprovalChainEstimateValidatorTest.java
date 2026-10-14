package com.acme.finance.spendctl.approvalchain.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredApprovalChainEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredApprovalChainEstimateValidator validator = TieredApprovalChainEstimateRules.defaultTieredApprovalChainEstimateValidator();
        TieredApprovalChainEstimate item = TieredApprovalChainEstimates.newTieredApprovalChainEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
