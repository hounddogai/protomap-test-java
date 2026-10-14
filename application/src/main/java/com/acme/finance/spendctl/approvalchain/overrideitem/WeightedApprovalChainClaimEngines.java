package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class WeightedApprovalChainClaimEngines {
    private WeightedApprovalChainClaimEngines() {}

    public static WeightedApprovalChainClaimEngine defaultWeightedApprovalChainClaimEngine(Registry flags) {
        return new WeightedApprovalChainClaimEngine(
                new ArrayList<>(List.of(
                        new FlaggedWeightedApprovalChainClaimAdjuster(flags, "weighted-approval-chain-claim-primary", 5.9),
                        new MinimumWeightedApprovalChainClaimAdjuster(6.9),
                        new WeightedApprovalChainClaimThresholdOffsetAdjuster(1.46))),
                new ArrayList<>(),
                4.9,
                57250.3);
    }
}
