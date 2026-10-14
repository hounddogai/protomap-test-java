package com.acme.finance.taxops.provision.summary;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionEstimateEngines {
    private ProvisionEstimateEngines() {}

    public static ProvisionEstimateEngine defaultProvisionEstimateEngine() {
        return new ProvisionEstimateEngine(
                new ArrayList<>(List.of(
                        new ProvisionEstimateRetriesOffsetAdjuster(1.89),
                        new MinimumProvisionEstimateAdjuster(18.4),
                        new CapProvisionEstimateAdjuster(31613.0))),
                new ArrayList<>(),
                0.0,
                53492.3);
    }
}
