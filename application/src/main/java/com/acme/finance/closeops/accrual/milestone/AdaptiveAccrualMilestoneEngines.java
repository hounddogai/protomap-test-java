package com.acme.finance.closeops.accrual.milestone;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveAccrualMilestoneEngines {
    private AdaptiveAccrualMilestoneEngines() {}

    public static AdaptiveAccrualMilestoneEngine defaultAdaptiveAccrualMilestoneEngine() {
        return new AdaptiveAccrualMilestoneEngine(
                new ArrayList<>(List.of(
                        new MinimumAdaptiveAccrualMilestoneAdjuster(47.2),
                        new CapAdaptiveAccrualMilestoneAdjuster(21625.0),
                        new RoundingAdaptiveAccrualMilestoneAdjuster(0.25))),
                new ArrayList<>(),
                4.0,
                55398.1);
    }
}
