package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class FallbackWithholdingExceptionEngines {
    private FallbackWithholdingExceptionEngines() {}

    public static FallbackWithholdingExceptionEngine defaultFallbackWithholdingExceptionEngine(Registry flags) {
        return new FallbackWithholdingExceptionEngine(
                new ArrayList<>(List.of(
                        new MinimumFallbackWithholdingExceptionAdjuster(19.8),
                        new FlaggedFallbackWithholdingExceptionAdjuster(flags, "fallback-withholding-exception-strict", 4.8),
                        new PercentFallbackWithholdingExceptionAdjuster(-13.7),
                        new TieredFallbackWithholdingExceptionAdjuster(
                                new ArrayList<>(List.of(4899.0, 4917.0)),
                                new ArrayList<>(List.of(0.95, 1.02))),
                        new RoundingFallbackWithholdingExceptionAdjuster(1.0))),
                new ArrayList<>(),
                3.6,
                63184.9);
    }
}
