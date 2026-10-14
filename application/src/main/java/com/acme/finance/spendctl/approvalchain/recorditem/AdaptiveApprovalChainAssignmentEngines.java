package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveApprovalChainAssignmentEngines {
    private AdaptiveApprovalChainAssignmentEngines() {}

    public static AdaptiveApprovalChainAssignmentEngine defaultAdaptiveApprovalChainAssignmentEngine(Registry flags) {
        return new AdaptiveApprovalChainAssignmentEngine(
                new ArrayList<>(List.of(
                        new CapAdaptiveApprovalChainAssignmentAdjuster(1469.0),
                        new FlaggedAdaptiveApprovalChainAssignmentAdjuster(
                                flags,
                                "adaptive-approval-chain-assignment-lenient",
                                10.0),
                        new TieredAdaptiveApprovalChainAssignmentAdjuster(
                                new ArrayList<>(List.of(954.0, 9933.0)),
                                new ArrayList<>(List.of(0.9, 1.08))),
                        new PercentAdaptiveApprovalChainAssignmentAdjuster(22.6))),
                new ArrayList<>(),
                2.3,
                73573.7);
    }
}
