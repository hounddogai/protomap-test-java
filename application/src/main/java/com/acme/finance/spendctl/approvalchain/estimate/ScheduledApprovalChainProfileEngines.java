package com.acme.finance.spendctl.approvalchain.estimate;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledApprovalChainProfileEngines {
    private ScheduledApprovalChainProfileEngines() {}

    public static ScheduledApprovalChainProfileEngine defaultScheduledApprovalChainProfileEngine() {
        return new ScheduledApprovalChainProfileEngine(
                new ArrayList<>(List.of(
                        new RoundingScheduledApprovalChainProfileAdjuster(0.5),
                        new MinimumScheduledApprovalChainProfileAdjuster(13.0),
                        new PercentScheduledApprovalChainProfileAdjuster(5.8),
                        new ScheduledApprovalChainProfileEndsAtOffsetAdjuster(1.27))),
                new ArrayList<>(),
                1.6,
                95535.4);
    }
}
