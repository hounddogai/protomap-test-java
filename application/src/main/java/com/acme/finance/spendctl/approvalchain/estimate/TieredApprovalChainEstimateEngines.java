package com.acme.finance.spendctl.approvalchain.estimate;

import java.util.ArrayList;
import java.util.List;

public final class TieredApprovalChainEstimateEngines {
    private TieredApprovalChainEstimateEngines() {}

    public static TieredApprovalChainEstimateEngine defaultTieredApprovalChainEstimateEngine() {
        return new TieredApprovalChainEstimateEngine(
                new ArrayList<>(List.of(
                        new RoundingTieredApprovalChainEstimateAdjuster(5.0),
                        new MinimumTieredApprovalChainEstimateAdjuster(46.4),
                        new TieredApprovalChainEstimateStartsAtOffsetAdjuster(0.94))),
                new ArrayList<>(),
                0.6,
                76135.1);
    }
}
