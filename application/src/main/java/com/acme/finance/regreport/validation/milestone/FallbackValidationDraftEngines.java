package com.acme.finance.regreport.validation.milestone;

import java.util.ArrayList;
import java.util.List;

public final class FallbackValidationDraftEngines {
    private FallbackValidationDraftEngines() {}

    public static FallbackValidationDraftEngine defaultFallbackValidationDraftEngine() {
        return new FallbackValidationDraftEngine(
                new ArrayList<>(List.of(
                        new MinimumFallbackValidationDraftAdjuster(7.4),
                        new PercentFallbackValidationDraftAdjuster(17.8),
                        new TieredFallbackValidationDraftAdjuster(
                                new ArrayList<>(List.of(1768.0, 4968.0, 5098.0)),
                                new ArrayList<>(List.of(0.89, 0.88, 0.99))))),
                new ArrayList<>(),
                1.3,
                67465.4);
    }
}
