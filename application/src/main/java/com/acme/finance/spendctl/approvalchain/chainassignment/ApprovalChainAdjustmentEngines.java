package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ApprovalChainAdjustmentEngines {
    private ApprovalChainAdjustmentEngines() {}

    public static ApprovalChainAdjustmentEngine defaultApprovalChainAdjustmentEngine(Registry flags) {
        return new ApprovalChainAdjustmentEngine(
                new ArrayList<>(List.of(
                        new ApprovalChainAdjustmentScoreOffsetAdjuster(1.67),
                        new FlaggedApprovalChainAdjustmentAdjuster(flags, "approval-chain-adjustment-regional", 3.1),
                        new CapApprovalChainAdjustmentAdjuster(5001.0),
                        new SourceApprovalChainAdjustmentAdjuster(
                                new HashMap<>(Map.of("east", 1.0, "online", 0.84, "south", 0.79))),
                        new RoundingApprovalChainAdjustmentAdjuster(5.0),
                        new PercentApprovalChainAdjustmentAdjuster(-11.5))),
                new ArrayList<>(),
                2.7,
                16859.5);
    }
}
