package com.acme.finance.spendctl.approvalchain.batch;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ApprovalChainBatchEngines {
    private ApprovalChainBatchEngines() {}

    public static ApprovalChainBatchEngine defaultApprovalChainBatchEngine(Registry flags) {
        return new ApprovalChainBatchEngine(
                new ArrayList<>(List.of(
                        new FlaggedApprovalChainBatchAdjuster(flags, "approval-chain-batch-fallback", 8.1),
                        new PercentApprovalChainBatchAdjuster(1.0),
                        new RoundingApprovalChainBatchAdjuster(0.05),
                        new CapApprovalChainBatchAdjuster(36897.0),
                        new TitleApprovalChainBatchAdjuster(new HashMap<>(Map.of("retail", 1.36, "east", 0.72, "south", 0.99))))),
                new ArrayList<>(),
                2.7,
                10619.9);
    }
}
