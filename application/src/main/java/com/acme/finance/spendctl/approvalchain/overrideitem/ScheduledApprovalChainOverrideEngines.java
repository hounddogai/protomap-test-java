package com.acme.finance.spendctl.approvalchain.overrideitem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledApprovalChainOverrideEngines {
    private ScheduledApprovalChainOverrideEngines() {}

    public static ScheduledApprovalChainOverrideEngine defaultScheduledApprovalChainOverrideEngine(Registry flags) {
        return new ScheduledApprovalChainOverrideEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduledApprovalChainOverrideAdjuster(0.25),
                        new CapScheduledApprovalChainOverrideAdjuster(15635.0),
                        new FlaggedScheduledApprovalChainOverrideAdjuster(
                                flags,
                                "scheduled-approval-chain-override-batched",
                                8.3))),
                new ArrayList<>(),
                4.6,
                16057.8);
    }
}
