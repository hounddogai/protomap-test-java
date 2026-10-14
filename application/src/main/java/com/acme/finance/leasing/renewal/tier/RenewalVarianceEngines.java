package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class RenewalVarianceEngines {
    private RenewalVarianceEngines() {}

    public static RenewalVarianceEngine defaultRenewalVarianceEngine(Registry flags) {
        return new RenewalVarianceEngine(
                new ArrayList<>(List.of(
                        new MinimumRenewalVarianceAdjuster(41.3),
                        new RoundingRenewalVarianceAdjuster(0.5),
                        new PercentRenewalVarianceAdjuster(-22.5),
                        new RenewalVarianceFxRateOffsetAdjuster(0.56),
                        new CapRenewalVarianceAdjuster(21496.0),
                        new FlaggedRenewalVarianceAdjuster(flags, "renewal-variance-legacy", 8.5))),
                new ArrayList<>(),
                4.8,
                2463.6);
    }
}
