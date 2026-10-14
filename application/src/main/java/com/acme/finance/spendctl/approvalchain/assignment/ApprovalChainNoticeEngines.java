package com.acme.finance.spendctl.approvalchain.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ApprovalChainNoticeEngines {
    private ApprovalChainNoticeEngines() {}

    public static ApprovalChainNoticeEngine defaultApprovalChainNoticeEngine() {
        return new ApprovalChainNoticeEngine(
                new ArrayList<>(List.of(
                        new MinimumApprovalChainNoticeAdjuster(17.9),
                        new RoundingApprovalChainNoticeAdjuster(0.5),
                        new SegmentApprovalChainNoticeAdjuster(new HashMap<>(Map.of("online", 0.93, "north", 1.2))),
                        new TieredApprovalChainNoticeAdjuster(
                                new ArrayList<>(List.of(6508.0, 7715.0, 9687.0)),
                                new ArrayList<>(List.of(0.91, 1.15, 0.9))),
                        new ApprovalChainNoticeExposureOffsetAdjuster(1.32),
                        new PercentApprovalChainNoticeAdjuster(-19.2))),
                new ArrayList<>(),
                4.7,
                22132.6);
    }
}
