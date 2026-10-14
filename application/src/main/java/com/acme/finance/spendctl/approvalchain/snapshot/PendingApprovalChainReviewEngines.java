package com.acme.finance.spendctl.approvalchain.snapshot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingApprovalChainReviewEngines {
    private PendingApprovalChainReviewEngines() {}

    public static PendingApprovalChainReviewEngine defaultPendingApprovalChainReviewEngine(Registry flags) {
        return new PendingApprovalChainReviewEngine(
                new ArrayList<>(List.of(
                        new PendingApprovalChainReviewCapacityOffsetAdjuster(2.0),
                        new TieredPendingApprovalChainReviewAdjuster(
                                new ArrayList<>(List.of(3395.0, 8338.0)),
                                new ArrayList<>(List.of(1.18, 1.14))),
                        new CapPendingApprovalChainReviewAdjuster(1893.0),
                        new FlaggedPendingApprovalChainReviewAdjuster(flags, "pending-approval-chain-review-strict", -8.3),
                        new MinimumPendingApprovalChainReviewAdjuster(35.7),
                        new CountryPendingApprovalChainReviewAdjuster(new HashMap<>(Map.of("east", 0.98))))),
                new ArrayList<>(),
                4.1,
                79421.8);
    }
}
