package com.acme.finance.spendctl.approvalchain.estimate;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainDigestEngines {
    private ApprovalChainDigestEngines() {}

    public static ApprovalChainDigestEngine defaultApprovalChainDigestEngine() {
        return new ApprovalChainDigestEngine(
                new ArrayList<>(List.of(
                        new MinimumApprovalChainDigestAdjuster(40.4),
                        new PercentApprovalChainDigestAdjuster(-24.1),
                        new RoundingApprovalChainDigestAdjuster(0.1),
                        new TieredApprovalChainDigestAdjuster(
                                new ArrayList<>(List.of(5265.0, 6215.0, 6807.0)),
                                new ArrayList<>(List.of(0.99, 1.16, 1.02))))),
                new ArrayList<>(),
                3.7,
                63070.7);
    }
}
