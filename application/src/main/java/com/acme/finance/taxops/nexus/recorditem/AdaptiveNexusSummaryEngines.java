package com.acme.finance.taxops.nexus.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveNexusSummaryEngines {
    private AdaptiveNexusSummaryEngines() {}

    public static AdaptiveNexusSummaryEngine defaultAdaptiveNexusSummaryEngine() {
        return new AdaptiveNexusSummaryEngine(
                new ArrayList<>(List.of(
                        new CapAdaptiveNexusSummaryAdjuster(29132.0),
                        new MinimumAdaptiveNexusSummaryAdjuster(17.3),
                        new RoundingAdaptiveNexusSummaryAdjuster(1.0))),
                new ArrayList<>(),
                4.6,
                28376.6);
    }
}
