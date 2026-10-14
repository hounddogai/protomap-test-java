package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ApprovalChainVarianceEngines {
    private ApprovalChainVarianceEngines() {}

    public static ApprovalChainVarianceEngine defaultApprovalChainVarianceEngine(Registry flags) {
        return new ApprovalChainVarianceEngine(
                new ArrayList<>(List.of(
                        new NameApprovalChainVarianceAdjuster(new HashMap<>(Map.of("retail", 1.24, "north", 1.39))),
                        new MinimumApprovalChainVarianceAdjuster(48.6),
                        new FlaggedApprovalChainVarianceAdjuster(flags, "approval-chain-variance-rolling", -0.4),
                        new PercentApprovalChainVarianceAdjuster(7.8),
                        new CapApprovalChainVarianceAdjuster(15343.0),
                        new ApprovalChainVarianceExpiresAtOffsetAdjuster(0.97))),
                new ArrayList<>(),
                3.2,
                94502.6);
    }
}
