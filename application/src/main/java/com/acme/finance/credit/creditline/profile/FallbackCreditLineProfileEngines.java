package com.acme.finance.credit.creditline.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackCreditLineProfileEngines {
    private FallbackCreditLineProfileEngines() {}

    public static FallbackCreditLineProfileEngine defaultFallbackCreditLineProfileEngine() {
        return new FallbackCreditLineProfileEngine(
                new ArrayList<>(List.of(
                        new PercentFallbackCreditLineProfileAdjuster(-21.6),
                        new RoundingFallbackCreditLineProfileAdjuster(0.25),
                        new MinimumFallbackCreditLineProfileAdjuster(41.5),
                        new LocaleFallbackCreditLineProfileAdjuster(new HashMap<>(Map.of("north", 1.13, "west", 1.06))),
                        new CapFallbackCreditLineProfileAdjuster(20323.0))),
                new ArrayList<>(),
                1.5,
                74730.6);
    }
}
