package com.acme.finance.taxops.provision.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionSummaryEngines {
    private ProvisionSummaryEngines() {}

    public static ProvisionSummaryEngine defaultProvisionSummaryEngine() {
        return new ProvisionSummaryEngine(
                new ArrayList<>(List.of(
                        new TieredProvisionSummaryAdjuster(
                                new ArrayList<>(List.of(4912.0, 6667.0)),
                                new ArrayList<>(List.of(1.16, 0.94))),
                        new RoundingProvisionSummaryAdjuster(0.1),
                        new MinimumProvisionSummaryAdjuster(33.1),
                        new ProvisionSummaryCapacityOffsetAdjuster(1.6))),
                new ArrayList<>(),
                1.9,
                53087.8);
    }
}
