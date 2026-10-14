package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FallbackDeferralBundleEngines {
    private FallbackDeferralBundleEngines() {}

    public static FallbackDeferralBundleEngine defaultFallbackDeferralBundleEngine(Registry flags) {
        return new FallbackDeferralBundleEngine(
                new ArrayList<>(List.of(
                        new FlaggedFallbackDeferralBundleAdjuster(flags, "fallback-deferral-bundle-strict", 9.8),
                        new RoundingFallbackDeferralBundleAdjuster(0.1),
                        new MinimumFallbackDeferralBundleAdjuster(35.1))),
                new ArrayList<>(),
                0.7,
                7298.3);
    }
}
