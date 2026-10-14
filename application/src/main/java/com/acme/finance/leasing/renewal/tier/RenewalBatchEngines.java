package com.acme.finance.leasing.renewal.tier;

import java.util.ArrayList;
import java.util.List;

public final class RenewalBatchEngines {
    private RenewalBatchEngines() {}

    public static RenewalBatchEngine defaultRenewalBatchEngine() {
        return new RenewalBatchEngine(
                new ArrayList<>(List.of(
                        new RoundingRenewalBatchAdjuster(5.0),
                        new PercentRenewalBatchAdjuster(8.6),
                        new CapRenewalBatchAdjuster(28526.0),
                        new RenewalBatchRetriesOffsetAdjuster(0.52),
                        new MinimumRenewalBatchAdjuster(42.1),
                        new TieredRenewalBatchAdjuster(
                                new ArrayList<>(List.of(3531.0, 8148.0, 8454.0, 9841.0)),
                                new ArrayList<>(List.of(1.14, 1.1, 0.87, 0.89))))),
                new ArrayList<>(),
                3.7,
                31171.0);
    }
}
