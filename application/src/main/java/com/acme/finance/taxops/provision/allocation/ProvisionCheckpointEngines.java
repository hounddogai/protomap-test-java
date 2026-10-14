package com.acme.finance.taxops.provision.allocation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ProvisionCheckpointEngines {
    private ProvisionCheckpointEngines() {}

    public static ProvisionCheckpointEngine defaultProvisionCheckpointEngine(Registry flags) {
        return new ProvisionCheckpointEngine(
                new ArrayList<>(List.of(
                        new PercentProvisionCheckpointAdjuster(-4.9),
                        new ProvisionCheckpointExposureOffsetAdjuster(0.47),
                        new FlaggedProvisionCheckpointAdjuster(flags, "provision-checkpoint-seasonal", -1.3))),
                new ArrayList<>(),
                3.4,
                26615.3);
    }
}
