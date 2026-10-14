package com.acme.finance.spendctl.approvalchain.review;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainReviewEngines {
    private ApprovalChainReviewEngines() {}

    public static ApprovalChainReviewEngine defaultApprovalChainReviewEngine(Registry flags) {
        return new ApprovalChainReviewEngine(
                new ArrayList<>(List.of(
                        new FlaggedApprovalChainReviewAdjuster(flags, "approval-chain-review-primary", -8.6),
                        new PercentApprovalChainReviewAdjuster(15.1),
                        new TieredApprovalChainReviewAdjuster(
                                new ArrayList<>(List.of(1393.0, 8227.0)),
                                new ArrayList<>(List.of(0.93, 0.95))))),
                new ArrayList<>(),
                0.2,
                30997.7);
    }
}
