package com.acme.finance.regreport.filing.profile;

import java.util.ArrayList;
import java.util.List;

public final class ManualFilingTierEngines {
    private ManualFilingTierEngines() {}

    public static ManualFilingTierEngine defaultManualFilingTierEngine() {
        return new ManualFilingTierEngine(
                new ArrayList<>(List.of(
                        new TieredManualFilingTierAdjuster(
                                new ArrayList<>(List.of(2360.0, 7626.0)),
                                new ArrayList<>(List.of(1.16, 0.93))),
                        new MinimumManualFilingTierAdjuster(3.3),
                        new RoundingManualFilingTierAdjuster(5.0),
                        new PercentManualFilingTierAdjuster(-7.8),
                        new ManualFilingTierThresholdOffsetAdjuster(1.59))),
                new ArrayList<>(),
                1.4,
                49966.7);
    }
}
