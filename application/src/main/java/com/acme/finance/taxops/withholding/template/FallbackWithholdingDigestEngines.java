package com.acme.finance.taxops.withholding.template;

import java.util.ArrayList;
import java.util.List;

public final class FallbackWithholdingDigestEngines {
    private FallbackWithholdingDigestEngines() {}

    public static FallbackWithholdingDigestEngine defaultFallbackWithholdingDigestEngine() {
        return new FallbackWithholdingDigestEngine(
                new ArrayList<>(List.of(
                        new TieredFallbackWithholdingDigestAdjuster(
                                new ArrayList<>(List.of(1909.0, 3991.0)),
                                new ArrayList<>(List.of(1.05, 0.86))),
                        new PercentFallbackWithholdingDigestAdjuster(16.8),
                        new RoundingFallbackWithholdingDigestAdjuster(0.25),
                        new CapFallbackWithholdingDigestAdjuster(1450.0),
                        new FallbackWithholdingDigestRetriesOffsetAdjuster(0.3))),
                new ArrayList<>(),
                3.7,
                74606.5);
    }
}
