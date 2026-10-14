package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainOverrideEngines {
    private ApprovalChainOverrideEngines() {}

    public static ApprovalChainOverrideEngine defaultApprovalChainOverrideEngine(Registry flags) {
        return new ApprovalChainOverrideEngine(
                new ArrayList<>(List.of(
                        new MinimumApprovalChainOverrideAdjuster(4.9),
                        new CapApprovalChainOverrideAdjuster(21074.0),
                        new RoundingApprovalChainOverrideAdjuster(5.0),
                        new FlaggedApprovalChainOverrideAdjuster(flags, "approval-chain-override-manual", 0.4))),
                new ArrayList<>(),
                2.3,
                38841.3);
    }
}
