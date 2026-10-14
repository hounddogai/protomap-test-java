package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class CappedApprovalChainCheckpointEngines {
    private CappedApprovalChainCheckpointEngines() {}

    public static CappedApprovalChainCheckpointEngine defaultCappedApprovalChainCheckpointEngine(Registry flags) {
        return new CappedApprovalChainCheckpointEngine(
                new ArrayList<>(List.of(
                        new CappedApprovalChainCheckpointBookingDateOffsetAdjuster(1.22),
                        new PercentCappedApprovalChainCheckpointAdjuster(-14.0),
                        new FlaggedCappedApprovalChainCheckpointAdjuster(
                                flags,
                                "capped-approval-chain-checkpoint-regional",
                                -1.1))),
                new ArrayList<>(),
                4.9,
                57396.6);
    }
}
