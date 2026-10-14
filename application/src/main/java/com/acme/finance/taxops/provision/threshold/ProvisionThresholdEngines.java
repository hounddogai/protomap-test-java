package com.acme.finance.taxops.provision.threshold;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ProvisionThresholdEngines {
    private ProvisionThresholdEngines() {}

    public static ProvisionThresholdEngine defaultProvisionThresholdEngine(Registry flags) {
        return new ProvisionThresholdEngine(
                new ArrayList<>(List.of(
                        new CapProvisionThresholdAdjuster(38257.0),
                        new FlaggedProvisionThresholdAdjuster(flags, "provision-threshold-strict", -6.8),
                        new PercentProvisionThresholdAdjuster(3.0))),
                new ArrayList<>(),
                4.7,
                3102.6);
    }
}
