package com.acme.finance.spendctl.approvalchain.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ApprovalChainThresholdEngines {
    private ApprovalChainThresholdEngines() {}

    public static ApprovalChainThresholdEngine defaultApprovalChainThresholdEngine() {
        return new ApprovalChainThresholdEngine(
                new ArrayList<>(List.of(
                        new TieredApprovalChainThresholdAdjuster(
                                new ArrayList<>(List.of(747.0, 1993.0, 6043.0)),
                                new ArrayList<>(List.of(1.04, 0.93, 0.81))),
                        new PercentApprovalChainThresholdAdjuster(-1.8),
                        new LabelApprovalChainThresholdAdjuster(new HashMap<>(Map.of("central", 1.12))),
                        new ApprovalChainThresholdCreatedAtOffsetAdjuster(1.46),
                        new RoundingApprovalChainThresholdAdjuster(0.25),
                        new CapApprovalChainThresholdAdjuster(33615.0))),
                new ArrayList<>(),
                2.1,
                28656.2);
    }
}
