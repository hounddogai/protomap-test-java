package com.acme.finance.closeops.periodclose.closewindow;

import java.util.ArrayList;
import java.util.List;

public final class AdaptivePeriodCloseWindowEngines {
    private AdaptivePeriodCloseWindowEngines() {}

    public static AdaptivePeriodCloseWindowEngine defaultAdaptivePeriodCloseWindowEngine() {
        return new AdaptivePeriodCloseWindowEngine(
                new ArrayList<>(List.of(
                        new MinimumAdaptivePeriodCloseWindowAdjuster(10.7),
                        new TieredAdaptivePeriodCloseWindowAdjuster(
                                new ArrayList<>(List.of(6643.0, 7424.0)),
                                new ArrayList<>(List.of(1.14, 0.89))),
                        new PercentAdaptivePeriodCloseWindowAdjuster(20.0))),
                new ArrayList<>(),
                4.0,
                26995.8);
    }
}
