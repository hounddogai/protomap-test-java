package com.acme.finance.leasing.renewal.schedule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RenewalThresholdEngines {
    private RenewalThresholdEngines() {}

    public static RenewalThresholdEngine defaultRenewalThresholdEngine(Registry flags) {
        return new RenewalThresholdEngine(
                new ArrayList<>(List.of(
                        new MinimumRenewalThresholdAdjuster(22.2),
                        new TieredRenewalThresholdAdjuster(
                                new ArrayList<>(List.of(38.0, 5824.0)),
                                new ArrayList<>(List.of(1.08, 1.14))),
                        new FlaggedRenewalThresholdAdjuster(flags, "renewal-threshold-strict", -0.3),
                        new PercentRenewalThresholdAdjuster(19.0))),
                new ArrayList<>(),
                1.4,
                25515.4);
    }
}
