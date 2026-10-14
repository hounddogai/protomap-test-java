package com.acme.finance.spendctl.approvalchain.variance;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainTargetEngines {
    private ApprovalChainTargetEngines() {}

    public static ApprovalChainTargetEngine defaultApprovalChainTargetEngine() {
        return new ApprovalChainTargetEngine(
                new ArrayList<>(List.of(
                        new PercentApprovalChainTargetAdjuster(4.5),
                        new ApprovalChainTargetFloorValueOffsetAdjuster(0.43),
                        new CapApprovalChainTargetAdjuster(15654.0),
                        new MinimumApprovalChainTargetAdjuster(31.7))),
                new ArrayList<>(),
                2.1,
                57877.9);
    }
}
