package com.acme.finance.spendctl.approvalchain.summary;

import java.util.ArrayList;
import java.util.List;

public final class GlobalApprovalChainAdjustmentEngines {
    private GlobalApprovalChainAdjustmentEngines() {}

    public static GlobalApprovalChainAdjustmentEngine defaultGlobalApprovalChainAdjustmentEngine() {
        return new GlobalApprovalChainAdjustmentEngine(
                new ArrayList<>(List.of(
                        new RoundingGlobalApprovalChainAdjustmentAdjuster(1.0),
                        new PercentGlobalApprovalChainAdjustmentAdjuster(22.7),
                        new MinimumGlobalApprovalChainAdjustmentAdjuster(38.3))),
                new ArrayList<>(),
                3.1,
                96286.1);
    }
}
