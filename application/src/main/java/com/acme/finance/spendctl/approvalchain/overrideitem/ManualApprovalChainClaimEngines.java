package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ManualApprovalChainClaimEngines {
    private ManualApprovalChainClaimEngines() {}

    public static ManualApprovalChainClaimEngine defaultManualApprovalChainClaimEngine(Registry flags) {
        return new ManualApprovalChainClaimEngine(
                new ArrayList<>(List.of(
                        new MinimumManualApprovalChainClaimAdjuster(9.8),
                        new PercentManualApprovalChainClaimAdjuster(-22.6),
                        new RoundingManualApprovalChainClaimAdjuster(0.5),
                        new FlaggedManualApprovalChainClaimAdjuster(flags, "manual-approval-chain-claim-fallback", -1.3))),
                new ArrayList<>(),
                1.5,
                20081.9);
    }
}
