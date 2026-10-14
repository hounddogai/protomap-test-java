package com.acme.finance.taxops.filing.manifest;

import java.util.ArrayList;
import java.util.List;

public final class FilingTargetEngines {
    private FilingTargetEngines() {}

    public static FilingTargetEngine defaultFilingTargetEngine() {
        return new FilingTargetEngine(
                new ArrayList<>(List.of(
                        new MinimumFilingTargetAdjuster(38.5),
                        new PercentFilingTargetAdjuster(7.7),
                        new FilingTargetBudgetOffsetAdjuster(0.72),
                        new TieredFilingTargetAdjuster(
                                new ArrayList<>(List.of(2974.0, 5302.0, 6892.0)),
                                new ArrayList<>(List.of(1.0, 0.85, 1.17))))),
                new ArrayList<>(),
                1.9,
                2920.0);
    }
}
