package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainMilestoneEngines {
    private ApprovalChainMilestoneEngines() {}

    public static ApprovalChainMilestoneEngine defaultApprovalChainMilestoneEngine(Registry flags) {
        return new ApprovalChainMilestoneEngine(
                new ArrayList<>(List.of(
                        new TieredApprovalChainMilestoneAdjuster(
                                new ArrayList<>(List.of(2639.0, 7495.0)),
                                new ArrayList<>(List.of(1.03, 0.97))),
                        new FlaggedApprovalChainMilestoneAdjuster(flags, "approval-chain-milestone-weighted", 3.8),
                        new PercentApprovalChainMilestoneAdjuster(-13.6))),
                new ArrayList<>(),
                3.4,
                50061.2);
    }
}
