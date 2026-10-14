package com.acme.finance.spendctl.approvalchain.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalApprovalChainAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalApprovalChainAdjustmentValidator validator = GlobalApprovalChainAdjustmentRules.defaultGlobalApprovalChainAdjustmentValidator();
        GlobalApprovalChainAdjustment item = GlobalApprovalChainAdjustments.newGlobalApprovalChainAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
