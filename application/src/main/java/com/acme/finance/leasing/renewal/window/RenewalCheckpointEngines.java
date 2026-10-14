package com.acme.finance.leasing.renewal.window;

import java.util.ArrayList;
import java.util.List;

public final class RenewalCheckpointEngines {
    private RenewalCheckpointEngines() {}

    public static RenewalCheckpointEngine defaultRenewalCheckpointEngine() {
        return new RenewalCheckpointEngine(
                new ArrayList<>(List.of(
                        new TieredRenewalCheckpointAdjuster(
                                new ArrayList<>(List.of(5422.0, 6593.0, 8443.0)),
                                new ArrayList<>(List.of(0.93, 0.83, 1.04))),
                        new MinimumRenewalCheckpointAdjuster(9.6),
                        new RenewalCheckpointCreatedAtOffsetAdjuster(1.24),
                        new CapRenewalCheckpointAdjuster(47688.0))),
                new ArrayList<>(),
                2.0,
                33569.9);
    }
}
