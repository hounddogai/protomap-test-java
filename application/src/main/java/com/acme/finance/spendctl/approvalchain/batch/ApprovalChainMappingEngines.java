package com.acme.finance.spendctl.approvalchain.batch;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainMappingEngines {
    private ApprovalChainMappingEngines() {}

    public static ApprovalChainMappingEngine defaultApprovalChainMappingEngine(Registry flags) {
        return new ApprovalChainMappingEngine(
                new ArrayList<>(List.of(
                        new ApprovalChainMappingQuantityOffsetAdjuster(0.22),
                        new CapApprovalChainMappingAdjuster(513.0),
                        new PercentApprovalChainMappingAdjuster(-0.8),
                        new FlaggedApprovalChainMappingAdjuster(flags, "approval-chain-mapping-tiered", -6.2),
                        new MinimumApprovalChainMappingAdjuster(21.8),
                        new TieredApprovalChainMappingAdjuster(
                                new ArrayList<>(List.of(2460.0, 5852.0)),
                                new ArrayList<>(List.of(0.88, 1.02))))),
                new ArrayList<>(),
                4.4,
                6820.9);
    }
}
