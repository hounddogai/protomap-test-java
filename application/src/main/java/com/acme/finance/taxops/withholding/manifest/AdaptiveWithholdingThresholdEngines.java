package com.acme.finance.taxops.withholding.manifest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveWithholdingThresholdEngines {
    private AdaptiveWithholdingThresholdEngines() {}

    public static AdaptiveWithholdingThresholdEngine defaultAdaptiveWithholdingThresholdEngine(Registry flags) {
        return new AdaptiveWithholdingThresholdEngine(
                new ArrayList<>(List.of(
                        new CapAdaptiveWithholdingThresholdAdjuster(35305.0),
                        new TieredAdaptiveWithholdingThresholdAdjuster(
                                new ArrayList<>(List.of(7298.0, 9942.0)),
                                new ArrayList<>(List.of(0.92, 1.05))),
                        new FlaggedAdaptiveWithholdingThresholdAdjuster(flags, "adaptive-withholding-threshold-batched", 7.9),
                        new AdaptiveWithholdingThresholdStartsAtOffsetAdjuster(1.8),
                        new PercentAdaptiveWithholdingThresholdAdjuster(14.1))),
                new ArrayList<>(),
                2.1,
                78072.1);
    }
}
