package com.acme.finance.credit.exposure.claim;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ExposureClaimEngines {
    private ExposureClaimEngines() {}

    public static ExposureClaimEngine defaultExposureClaimEngine(Registry flags) {
        return new ExposureClaimEngine(
                new ArrayList<>(List.of(
                        new PercentExposureClaimAdjuster(6.9),
                        new TieredExposureClaimAdjuster(
                                new ArrayList<>(List.of(3667.0, 9069.0, 9725.0)),
                                new ArrayList<>(List.of(1.1, 0.93, 0.83))),
                        new FlaggedExposureClaimAdjuster(flags, "exposure-claim-strict", 2.7),
                        new CapExposureClaimAdjuster(47212.0))),
                new ArrayList<>(),
                1.2,
                73873.7);
    }
}
