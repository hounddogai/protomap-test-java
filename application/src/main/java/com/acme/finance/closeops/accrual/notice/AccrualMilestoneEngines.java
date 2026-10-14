package com.acme.finance.closeops.accrual.notice;

import java.util.ArrayList;
import java.util.List;

public final class AccrualMilestoneEngines {
    private AccrualMilestoneEngines() {}

    public static AccrualMilestoneEngine defaultAccrualMilestoneEngine() {
        return new AccrualMilestoneEngine(
                new ArrayList<>(List.of(
                        new AccrualMilestoneMinimumOffsetAdjuster(0.54),
                        new MinimumAccrualMilestoneAdjuster(13.9),
                        new RoundingAccrualMilestoneAdjuster(1.0))),
                new ArrayList<>(),
                5.0,
                91504.4);
    }
}
