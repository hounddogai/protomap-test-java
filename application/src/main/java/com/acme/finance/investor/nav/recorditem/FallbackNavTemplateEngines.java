package com.acme.finance.investor.nav.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FallbackNavTemplateEngines {
    private FallbackNavTemplateEngines() {}

    public static FallbackNavTemplateEngine defaultFallbackNavTemplateEngine(Registry flags) {
        return new FallbackNavTemplateEngine(
                new ArrayList<>(List.of(
                        new RoundingFallbackNavTemplateAdjuster(5.0),
                        new FlaggedFallbackNavTemplateAdjuster(flags, "fallback-nav-template-rolling", -4.7),
                        new TieredFallbackNavTemplateAdjuster(
                                new ArrayList<>(List.of(1877.0, 7697.0, 8213.0, 8740.0)),
                                new ArrayList<>(List.of(1.2, 1.05, 1.03, 1.04))),
                        new MinimumFallbackNavTemplateAdjuster(14.6),
                        new CapFallbackNavTemplateAdjuster(23799.0))),
                new ArrayList<>(),
                1.2,
                3831.2);
    }
}
