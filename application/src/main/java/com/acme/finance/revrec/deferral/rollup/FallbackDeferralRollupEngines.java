package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FallbackDeferralRollupEngines {
    private FallbackDeferralRollupEngines() {}

    public static FallbackDeferralRollupEngine defaultFallbackDeferralRollupEngine(Registry flags) {
        return new FallbackDeferralRollupEngine(
                new ArrayList<>(List.of(
                        new FallbackDeferralRollupRatioOffsetAdjuster(0.96),
                        new RoundingFallbackDeferralRollupAdjuster(0.5),
                        new FlaggedFallbackDeferralRollupAdjuster(flags, "fallback-deferral-rollup-regional", 9.5),
                        new CapFallbackDeferralRollupAdjuster(39973.0))),
                new ArrayList<>(),
                2.8,
                62552.4);
    }
}
