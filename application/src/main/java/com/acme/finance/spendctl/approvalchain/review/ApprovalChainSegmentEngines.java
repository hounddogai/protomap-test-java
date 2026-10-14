package com.acme.finance.spendctl.approvalchain.review;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ApprovalChainSegmentEngines {
    private ApprovalChainSegmentEngines() {}

    public static ApprovalChainSegmentEngine defaultApprovalChainSegmentEngine(Registry flags) {
        return new ApprovalChainSegmentEngine(
                new ArrayList<>(List.of(
                        new FlaggedApprovalChainSegmentAdjuster(flags, "approval-chain-segment-capped", -9.3),
                        new CapApprovalChainSegmentAdjuster(6070.0),
                        new RoundingApprovalChainSegmentAdjuster(5.0),
                        new LabelApprovalChainSegmentAdjuster(new HashMap<>(Map.of("west", 1.36))),
                        new ApprovalChainSegmentTenorDaysOffsetAdjuster(0.08),
                        new MinimumApprovalChainSegmentAdjuster(3.0))),
                new ArrayList<>(),
                1.3,
                69452.3);
    }
}
