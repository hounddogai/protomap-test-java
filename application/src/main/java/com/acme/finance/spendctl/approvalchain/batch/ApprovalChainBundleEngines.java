package com.acme.finance.spendctl.approvalchain.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ApprovalChainBundleEngines {
    private ApprovalChainBundleEngines() {}

    public static ApprovalChainBundleEngine defaultApprovalChainBundleEngine() {
        return new ApprovalChainBundleEngine(
                new ArrayList<>(List.of(
                        new LabelApprovalChainBundleAdjuster(new HashMap<>(Map.of("west", 0.85))),
                        new TieredApprovalChainBundleAdjuster(
                                new ArrayList<>(List.of(4064.0, 6932.0)),
                                new ArrayList<>(List.of(0.89, 0.97))),
                        new ApprovalChainBundleInterestRateOffsetAdjuster(1.61))),
                new ArrayList<>(),
                2.2,
                71302.6);
    }
}
