package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LegacyApprovalChainSegmentEngines {
    private LegacyApprovalChainSegmentEngines() {}

    public static LegacyApprovalChainSegmentEngine defaultLegacyApprovalChainSegmentEngine() {
        return new LegacyApprovalChainSegmentEngine(
                new ArrayList<>(List.of(
                        new TieredLegacyApprovalChainSegmentAdjuster(
                                new ArrayList<>(List.of(2200.0, 5000.0, 6491.0)),
                                new ArrayList<>(List.of(1.19, 1.12, 1.02))),
                        new MinimumLegacyApprovalChainSegmentAdjuster(18.5),
                        new PercentLegacyApprovalChainSegmentAdjuster(-2.3),
                        new CategoryLegacyApprovalChainSegmentAdjuster(new HashMap<>(Map.of("online", 1.21))))),
                new ArrayList<>(),
                4.1,
                52343.5);
    }
}
