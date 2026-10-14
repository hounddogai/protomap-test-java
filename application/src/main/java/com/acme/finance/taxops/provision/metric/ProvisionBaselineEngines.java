package com.acme.finance.taxops.provision.metric;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionBaselineEngines {
    private ProvisionBaselineEngines() {}

    public static ProvisionBaselineEngine defaultProvisionBaselineEngine() {
        return new ProvisionBaselineEngine(
                new ArrayList<>(List.of(
                        new TieredProvisionBaselineAdjuster(
                                new ArrayList<>(List.of(345.0, 2176.0, 4685.0)),
                                new ArrayList<>(List.of(0.89, 0.9, 0.99))),
                        new MinimumProvisionBaselineAdjuster(32.7),
                        new ProvisionBaselineFxRateOffsetAdjuster(0.34),
                        new PercentProvisionBaselineAdjuster(12.2))),
                new ArrayList<>(),
                1.2,
                99361.5);
    }
}
