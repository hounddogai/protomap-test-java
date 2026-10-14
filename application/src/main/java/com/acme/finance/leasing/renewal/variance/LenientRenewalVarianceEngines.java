package com.acme.finance.leasing.renewal.variance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientRenewalVarianceEngines {
    private LenientRenewalVarianceEngines() {}

    public static LenientRenewalVarianceEngine defaultLenientRenewalVarianceEngine(Registry flags) {
        return new LenientRenewalVarianceEngine(
                new ArrayList<>(List.of(
                        new FlaggedLenientRenewalVarianceAdjuster(flags, "lenient-renewal-variance-fallback", -7.5),
                        new RoundingLenientRenewalVarianceAdjuster(0.25),
                        new TieredLenientRenewalVarianceAdjuster(
                                new ArrayList<>(List.of(2469.0, 3117.0, 3208.0, 9045.0)),
                                new ArrayList<>(List.of(0.86, 1.09, 0.98, 0.95))),
                        new MinimumLenientRenewalVarianceAdjuster(8.8))),
                new ArrayList<>(),
                4.1,
                8882.1);
    }
}
