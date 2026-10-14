package com.acme.finance.fpna.variance.variancebundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PendingVarianceCycleEngines {
    private PendingVarianceCycleEngines() {}

    public static PendingVarianceCycleEngine defaultPendingVarianceCycleEngine(Registry flags) {
        return new PendingVarianceCycleEngine(
                new ArrayList<>(List.of(
                        new PendingVarianceCycleTaxRateOffsetAdjuster(1.78),
                        new TitlePendingVarianceCycleAdjuster(new HashMap<>(Map.of("retail", 0.86))),
                        new CapPendingVarianceCycleAdjuster(34929.0),
                        new MinimumPendingVarianceCycleAdjuster(28.1),
                        new FlaggedPendingVarianceCycleAdjuster(flags, "pending-variance-cycle-adaptive", -4.2),
                        new PercentPendingVarianceCycleAdjuster(6.7))),
                new ArrayList<>(),
                4.0,
                46088.9);
    }
}
