package com.acme.finance.investor.distribution.review;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PendingDistributionOverrideEngines {
    private PendingDistributionOverrideEngines() {}

    public static PendingDistributionOverrideEngine defaultPendingDistributionOverrideEngine(Registry flags) {
        return new PendingDistributionOverrideEngine(
                new ArrayList<>(List.of(
                        new MinimumPendingDistributionOverrideAdjuster(13.7),
                        new PendingDistributionOverridePriorityOffsetAdjuster(0.82),
                        new RoundingPendingDistributionOverrideAdjuster(0.1),
                        new TieredPendingDistributionOverrideAdjuster(
                                new ArrayList<>(List.of(1838.0, 5245.0, 6399.0)),
                                new ArrayList<>(List.of(0.95, 0.86, 1.16))),
                        new PercentPendingDistributionOverrideAdjuster(-11.4),
                        new FlaggedPendingDistributionOverrideAdjuster(flags, "pending-distribution-override-batched", 5.4))),
                new ArrayList<>(),
                0.7,
                97447.9);
    }
}
