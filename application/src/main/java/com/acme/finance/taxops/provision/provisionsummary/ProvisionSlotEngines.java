package com.acme.finance.taxops.provision.provisionsummary;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ProvisionSlotEngines {
    private ProvisionSlotEngines() {}

    public static ProvisionSlotEngine defaultProvisionSlotEngine(Registry flags) {
        return new ProvisionSlotEngine(
                new ArrayList<>(List.of(
                        new RoundingProvisionSlotAdjuster(0.1),
                        new MinimumProvisionSlotAdjuster(44.0),
                        new ProvisionSlotWeightOffsetAdjuster(0.57),
                        new CapProvisionSlotAdjuster(19007.0),
                        new FlaggedProvisionSlotAdjuster(flags, "provision-slot-legacy", -0.1))),
                new ArrayList<>(),
                3.8,
                12323.0);
    }
}
