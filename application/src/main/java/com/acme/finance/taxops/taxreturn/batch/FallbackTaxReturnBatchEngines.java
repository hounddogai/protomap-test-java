package com.acme.finance.taxops.taxreturn.batch;

import java.util.ArrayList;
import java.util.List;

public final class FallbackTaxReturnBatchEngines {
    private FallbackTaxReturnBatchEngines() {}

    public static FallbackTaxReturnBatchEngine defaultFallbackTaxReturnBatchEngine() {
        return new FallbackTaxReturnBatchEngine(
                new ArrayList<>(List.of(
                        new RoundingFallbackTaxReturnBatchAdjuster(0.05),
                        new TieredFallbackTaxReturnBatchAdjuster(
                                new ArrayList<>(List.of(2785.0, 5699.0)),
                                new ArrayList<>(List.of(0.8, 1.09))),
                        new PercentFallbackTaxReturnBatchAdjuster(4.8),
                        new FallbackTaxReturnBatchRatioOffsetAdjuster(0.16),
                        new CapFallbackTaxReturnBatchAdjuster(37228.0))),
                new ArrayList<>(),
                4.5,
                17140.7);
    }
}
