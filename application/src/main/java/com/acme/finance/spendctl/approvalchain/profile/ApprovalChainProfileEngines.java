package com.acme.finance.spendctl.approvalchain.profile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ApprovalChainProfileEngines {
    private ApprovalChainProfileEngines() {}

    public static ApprovalChainProfileEngine defaultApprovalChainProfileEngine(Registry flags) {
        return new ApprovalChainProfileEngine(
                new ArrayList<>(List.of(
                        new CapApprovalChainProfileAdjuster(44438.0),
                        new ApprovalChainProfileBatchSizeOffsetAdjuster(0.01),
                        new FlaggedApprovalChainProfileAdjuster(flags, "approval-chain-profile-manual", 4.5),
                        new PercentApprovalChainProfileAdjuster(13.7),
                        new SegmentApprovalChainProfileAdjuster(new HashMap<>(Map.of("online", 1.21))))),
                new ArrayList<>(),
                2.4,
                97290.7);
    }
}
