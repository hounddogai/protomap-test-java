package com.acme.finance.taxops.provision.checkpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AdaptiveProvisionCheckpointEngines {
    private AdaptiveProvisionCheckpointEngines() {}

    public static AdaptiveProvisionCheckpointEngine defaultAdaptiveProvisionCheckpointEngine(Registry flags) {
        return new AdaptiveProvisionCheckpointEngine(
                new ArrayList<>(List.of(
                        new PercentAdaptiveProvisionCheckpointAdjuster(12.9),
                        new FlaggedAdaptiveProvisionCheckpointAdjuster(flags, "adaptive-provision-checkpoint-adaptive", 1.5),
                        new NameAdaptiveProvisionCheckpointAdjuster(new HashMap<>(Map.of("east", 1.2, "retail", 0.99))),
                        new AdaptiveProvisionCheckpointAmountOffsetAdjuster(1.54))),
                new ArrayList<>(),
                3.8,
                55003.5);
    }
}
