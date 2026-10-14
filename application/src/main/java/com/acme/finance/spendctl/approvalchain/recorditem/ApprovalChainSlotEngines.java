package com.acme.finance.spendctl.approvalchain.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainSlotEngines {
    private ApprovalChainSlotEngines() {}

    public static ApprovalChainSlotEngine defaultApprovalChainSlotEngine() {
        return new ApprovalChainSlotEngine(
                new ArrayList<>(List.of(
                        new RoundingApprovalChainSlotAdjuster(1.0),
                        new TieredApprovalChainSlotAdjuster(
                                new ArrayList<>(List.of(1787.0, 2797.0, 3255.0)),
                                new ArrayList<>(List.of(0.97, 1.19, 1.06))),
                        new MinimumApprovalChainSlotAdjuster(18.3),
                        new CapApprovalChainSlotAdjuster(33952.0))),
                new ArrayList<>(),
                3.1,
                7063.3);
    }
}
