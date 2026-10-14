package com.acme.finance.spendctl.approvalchain.chainassignment;

import java.util.ArrayList;
import java.util.List;

public final class BatchedApprovalChainAssignmentEngines {
    private BatchedApprovalChainAssignmentEngines() {}

    public static BatchedApprovalChainAssignmentEngine defaultBatchedApprovalChainAssignmentEngine() {
        return new BatchedApprovalChainAssignmentEngine(
                new ArrayList<>(List.of(
                        new PercentBatchedApprovalChainAssignmentAdjuster(-5.2),
                        new TieredBatchedApprovalChainAssignmentAdjuster(
                                new ArrayList<>(List.of(369.0, 2023.0, 5632.0, 6041.0)),
                                new ArrayList<>(List.of(0.84, 1.03, 0.84, 1.16))),
                        new BatchedApprovalChainAssignmentDurationMinutesOffsetAdjuster(1.12))),
                new ArrayList<>(),
                3.4,
                6312.8);
    }
}
