package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryApprovalChainAssignmentEngines {
    private PrimaryApprovalChainAssignmentEngines() {}

    public static PrimaryApprovalChainAssignmentEngine defaultPrimaryApprovalChainAssignmentEngine() {
        return new PrimaryApprovalChainAssignmentEngine(
                new ArrayList<>(List.of(
                        new PercentPrimaryApprovalChainAssignmentAdjuster(8.9),
                        new PrimaryApprovalChainAssignmentDurationMinutesOffsetAdjuster(0.42),
                        new CapPrimaryApprovalChainAssignmentAdjuster(5432.0))),
                new ArrayList<>(),
                1.7,
                16367.2);
    }
}
