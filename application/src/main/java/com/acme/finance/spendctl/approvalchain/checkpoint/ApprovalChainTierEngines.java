package com.acme.finance.spendctl.approvalchain.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ApprovalChainTierEngines {
    private ApprovalChainTierEngines() {}

    public static ApprovalChainTierEngine defaultApprovalChainTierEngine() {
        return new ApprovalChainTierEngine(
                new ArrayList<>(List.of(
                        new ApprovalChainTierRetriesOffsetAdjuster(1.58),
                        new CapApprovalChainTierAdjuster(44247.0),
                        new RoundingApprovalChainTierAdjuster(0.5),
                        new UnitApprovalChainTierAdjuster(new HashMap<>(Map.of("west", 0.71, "central", 1.36))),
                        new TieredApprovalChainTierAdjuster(
                                new ArrayList<>(List.of(7353.0, 7714.0, 8807.0)),
                                new ArrayList<>(List.of(1.13, 0.88, 1.02))),
                        new PercentApprovalChainTierAdjuster(-6.6))),
                new ArrayList<>(),
                0.8,
                32635.9);
    }
}
