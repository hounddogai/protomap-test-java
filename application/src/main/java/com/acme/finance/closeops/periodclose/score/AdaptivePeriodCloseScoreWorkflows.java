package com.acme.finance.closeops.periodclose.score;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptivePeriodCloseScoreWorkflows {
    private AdaptivePeriodCloseScoreWorkflows() {}

    public static AdaptivePeriodCloseScoreService newAdaptivePeriodCloseScoreService(AdaptivePeriodCloseScoreStore store, Clock clock) {
        return new AdaptivePeriodCloseScoreService(
                store,
                AdaptivePeriodCloseScoreRules.defaultAdaptivePeriodCloseScoreValidator(),
                clock,
                new ArrayList<>());
    }
}
