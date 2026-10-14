package com.acme.finance.closeops.periodclose.slot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptivePeriodCloseEstimateWorkflows {
    private AdaptivePeriodCloseEstimateWorkflows() {}

    public static AdaptivePeriodCloseEstimateManager newAdaptivePeriodCloseEstimateManager(AdaptivePeriodCloseEstimateStore store, Clock clock) {
        return new AdaptivePeriodCloseEstimateManager(
                store,
                AdaptivePeriodCloseEstimateRules.defaultAdaptivePeriodCloseEstimateValidator(),
                clock,
                new ArrayList<>());
    }
}
