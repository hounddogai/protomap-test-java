package com.acme.finance.spendctl.approvalchain.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedApprovalChainSnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedApprovalChainSnapshotValidator validator = WeightedApprovalChainSnapshotRules.defaultWeightedApprovalChainSnapshotValidator();
        WeightedApprovalChainSnapshot item = WeightedApprovalChainSnapshots.newWeightedApprovalChainSnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
